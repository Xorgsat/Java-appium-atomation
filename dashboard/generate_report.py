#!/usr/bin/env python3
"""
Generate test report JSON from Maven Surefire + debug/failures for the dashboard.
Run after: mvn test (or run-all-tests.cmd)
Usage: python generate_report.py [project_root]
  project_root defaults to parent of dashboard/ (project root).
Output: dashboard/report.json (and optionally report_standalone.html)
"""
import json
import re
import sys
from pathlib import Path

# Default: assume script lives in project/dashboard/
DASHBOARD_DIR = Path(__file__).resolve().parent
PROJECT_ROOT = DASHBOARD_DIR.parent


def parse_surefire_junit_xml(xml_path: Path) -> list[dict]:
    """Parse a single TEST-*.xml (JUnit format from TestNG). Returns list of test case dicts."""
    import xml.etree.ElementTree as ET

    cases = []
    try:
        tree = ET.parse(xml_path)
        root = tree.getroot()
        classname = root.get("name", "")
        for tc in root.findall(".//testcase"):
            name = tc.get("name", "")
            time_sec = float(tc.get("time", 0) or 0)
            status = "pass"
            failure_message = None
            failure_detail = None

            fail = tc.find("failure")
            err = tc.find("error")
            skip = tc.find("skipped")

            if fail is not None:
                status = "fail"
                failure_message = (fail.get("message") or "").strip()
                failure_detail = (fail.text or "").strip() if fail.text else None
            elif err is not None:
                status = "fail"
                failure_message = (err.get("message") or "").strip()
                failure_detail = (err.text or "").strip() if err.text else None
            elif skip is not None:
                status = "skip"
                failure_message = (skip.get("message") or "").strip() or None

            # Shorten failure message for display (first line or first 300 chars)
            if failure_message and len(failure_message) > 400:
                failure_message = failure_message[:397] + "..."

            cases.append({
                "class": classname,
                "name": name,
                "status": status,
                "duration": round(time_sec, 2),
                "failureReason": failure_message,
                "failureDetail": failure_detail,
            })
    except Exception as e:
        cases.append({
            "class": str(xml_path),
            "name": "(parse error)",
            "status": "fail",
            "duration": 0,
            "failureReason": str(e),
            "failureDetail": None,
        })
    return cases


def load_debug_failures(debug_failures_dir: Path) -> dict[str, str]:
    """
    Parse debug/failures/*.txt. Key = 'ClassName#methodName' (normalized), value = full reason text.
    We match by class + method; filename format: TestClass_testMethod_20260226_155156.txt
    """
    out = {}
    if not debug_failures_dir.is_dir():
        return out
    for f in debug_failures_dir.glob("*.txt"):
        try:
            text = f.read_text(encoding="utf-8", errors="replace")
            # First line: "Test: ClassName#methodName"
            m = re.search(r"^Test:\s*([^\s#]+)#(\S+)", text, re.MULTILINE)
            if m:
                class_name, method_name = m.group(1).strip(), m.group(2).strip()
                key = f"{class_name}#{method_name}"
                # Extract Message: ... for short reason
                msg_m = re.search(r"^Message:\s*(.+?)(?=\n\n|\nStack)", text, re.DOTALL | re.MULTILINE)
                reason = msg_m.group(1).strip() if msg_m else text[:500]
                if len(reason) > 400:
                    reason = reason[:397] + "..."
                out[key] = reason
        except Exception:
            pass
    return out


def collect_all_tests(project_root: Path) -> tuple[list[dict], dict]:
    """Collect tests from Surefire JUnit XMLs and enrich with debug/failures."""
    surefire_junit = project_root / "target" / "surefire-reports" / "junitreports"
    debug_failures_dir = project_root / "debug" / "failures"
    failure_reasons = load_debug_failures(debug_failures_dir)

    all_cases = []
    if surefire_junit.is_dir():
        for xml_path in sorted(surefire_junit.glob("TEST-*.xml")):
            cases = parse_surefire_junit_xml(xml_path)
            for c in cases:
                # Enrich with debug/failures if we have a clearer reason
                short_class = c["class"].split(".")[-1] if "." in c["class"] else c["class"]
                key = f"{short_class}#{c['name']}"
                full_key = f"{c['class'].split('.')[-1]}#{c['name']}"
                if c["status"] == "fail" and (failure_reasons.get(key) or failure_reasons.get(full_key)):
                    c["failureReason"] = failure_reasons.get(key) or failure_reasons.get(full_key)
                all_cases.append(c)

    # Sort: failed first, then skipped, then passed; then by class and name
    def order(t):
        return (0 if t["status"] == "fail" else (1 if t["status"] == "skip" else 2), t["class"], t["name"])

    all_cases.sort(key=order)
    return all_cases, failure_reasons


def build_summary(cases: list[dict]) -> dict:
    total = len(cases)
    passed = sum(1 for c in cases if c["status"] == "pass")
    failed = sum(1 for c in cases if c["status"] == "fail")
    skipped = sum(1 for c in cases if c["status"] == "skip")
    duration = sum(c["duration"] for c in cases)
    return {
        "total": total,
        "passed": passed,
        "failed": failed,
        "skipped": skipped,
        "duration": round(duration, 1),
    }


def main():
    project_root = Path(sys.argv[1]).resolve() if len(sys.argv) > 1 else PROJECT_ROOT
    cases, _ = collect_all_tests(project_root)
    summary = build_summary(cases)

    report = {
        "summary": summary,
        "tests": cases,
        "generatedFrom": str(project_root),
    }

    report_json_path = DASHBOARD_DIR / "report.json"
    report_json_path.write_text(json.dumps(report, indent=2), encoding="utf-8")
    print(f"Wrote {report_json_path} ({summary['total']} tests, {summary['passed']} passed, {summary['failed']} failed, {summary['skipped']} skipped)")

    # Write standalone HTML with embedded JSON so user can open without a server
    standalone_path = DASHBOARD_DIR / "report_standalone.html"
    index_path = DASHBOARD_DIR / "index.html"
    if index_path.exists():
        html = index_path.read_text(encoding="utf-8")
        inject = f'<script>window.REPORT_DATA = {json.dumps(report)};</script>'
        if "<head>" in html:
            html = html.replace("<head>", "<head>" + inject, 1)
        else:
            html = inject + html
        standalone_path.write_text(html, encoding="utf-8")
        print(f"Wrote {standalone_path} (open in browser to view without a server)")


if __name__ == "__main__":
    main()
