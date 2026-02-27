#!/usr/bin/env python3
"""
Verify test run outcome from Surefire reports and screenshots.
Run after: mvn test (e.g. .\\mvnw.cmd test "-Dsuite=testng-positive.xml")
Usage: python scripts/verify-from-screenshots.py [surefire-reports-dir]
"""
import sys
import xml.etree.ElementTree as ET
from pathlib import Path
from datetime import datetime, timedelta

PROJECT_ROOT = Path(__file__).resolve().parent.parent
SCREENSHOTS_DIR = PROJECT_ROOT / "screenshots"
DEFAULT_SUREFIRE_DIR = PROJECT_ROOT / "target" / "surefire-reports"


def find_latest_surefire_report(surefire_dir: Path) -> Path | None:
    if not surefire_dir.is_dir():
        return None
    candidates = list(surefire_dir.glob("TEST-*.xml"))
    if not candidates:
        r = surefire_dir / "testng-results.xml"
        if r.exists():
            return r
        return None
    for c in candidates:
        if "TestSuite" in c.name:
            return c
    return max(candidates, key=lambda p: p.stat().st_mtime)


def parse_surefire_summary(xml_path: Path) -> dict:
    out = {"tests": 0, "failures": 0, "errors": 0, "skipped": 0, "time": 0}
    try:
        tree = ET.parse(xml_path)
        root = tree.getroot()
        out["tests"] = int(root.get("tests", 0))
        out["failures"] = int(root.get("failures", 0))
        out["errors"] = int(root.get("errors", 0))
        out["skipped"] = int(root.get("skipped", 0))
        out["time"] = float(root.get("time", 0))
        return out
    except Exception as e:
        out["parse_error"] = str(e)
        return out


def get_recent_screenshots(screenshots_dir: Path, within_minutes: int = 120) -> list:
    if not screenshots_dir.is_dir():
        return []
    cutoff = datetime.now() - timedelta(minutes=within_minutes)
    result = []
    for f in screenshots_dir.glob("*.png"):
        try:
            mtime = datetime.fromtimestamp(f.stat().st_mtime)
            if mtime >= cutoff:
                result.append((f, mtime))
        except OSError:
            pass
    result.sort(key=lambda x: x[1], reverse=True)
    return result


def infer_from_screenshots(recent: list) -> dict:
    names = [p.stem for p, _ in recent]
    return {
        "stuck_at_otp": any("DEBUG_OTP_SCREEN_MISSING" in n for n in names),
        "stuck_at_get_otp_button": any("DEBUG_GET_OTP" in n for n in names),
        "stuck_at_phone": any("DEBUG_PHONE" in n for n in names),
        "login_reached": any("setup_02_after_login" in n for n in names),
        "teardown_captured": any("teardown_final" in n for n in names),
        "debug_screenshots": [n for n in names if n.startswith("DEBUG_")],
    }


def main():
    surefire_dir = Path(sys.argv[1]) if len(sys.argv) > 1 else DEFAULT_SUREFIRE_DIR
    xml_path = find_latest_surefire_report(surefire_dir)

    print("=" * 60)
    print("  VERIFICATION FROM TEST RUN & SCREENSHOTS")
    print("=" * 60)

    if xml_path and xml_path.exists():
        summary = parse_surefire_summary(xml_path)
        if summary.get("parse_error"):
            print(f"\n[WARN] Could not parse {xml_path}: {summary['parse_error']}")
        else:
            print(f"\nReport: {xml_path.name}")
            print(f"  Tests:   {summary['tests']}")
            print(f"  Failures: {summary['failures']}")
            print(f"  Errors:  {summary['errors']}")
            print(f"  Skipped: {summary['skipped']}")
            print(f"  Time:    {summary['time']:.1f}s")
            if summary["failures"] + summary["errors"] > 0:
                print("  Result:  FAILED")
            elif summary["skipped"] == summary["tests"]:
                print("  Result:  ALL SKIPPED (e.g. setup failed)")
            else:
                print("  Result:  PASSED")
    else:
        print(f"\n[WARN] No Surefire report found in {surefire_dir}")

    recent = get_recent_screenshots(SCREENSHOTS_DIR, within_minutes=120)
    print(f"\nScreenshots (last 2h): {len(recent)} files in {SCREENSHOTS_DIR}")

    if recent:
        inferred = infer_from_screenshots(recent)
        print("\n  Inferred from screenshots:")
        if inferred["stuck_at_otp"]:
            print("    - STUCK AT OTP SCREEN (DEBUG_OTP_SCREEN_MISSING captured)")
        if inferred["stuck_at_get_otp_button"]:
            print("    - STUCK: Get OTP button not found (DEBUG_GET_OTP_* captured)")
        if inferred["stuck_at_phone"]:
            print("    - STUCK: Phone field / entry issue (DEBUG_PHONE_* captured)")
        if inferred["login_reached"]:
            print("    - Login flow completed (setup_02_after_login captured)")
        if inferred["teardown_captured"]:
            print("    - Teardown screenshot taken")
        if inferred["debug_screenshots"]:
            print(f"    - Debug screenshots: {inferred['debug_screenshots'][:10]}")
        if not any([inferred["stuck_at_otp"], inferred["stuck_at_get_otp_button"], inferred["stuck_at_phone"], inferred["login_reached"]]):
            print("    - No login/OTP-related screenshots in recent set")
    else:
        print("  No recent screenshots found.")

    print("\n" + "=" * 60)


if __name__ == "__main__":
    main()
