#!/usr/bin/env python3
"""
Enterprise Section 1: Test Type Coverage Audit.
Scans test classes and categorizes tests into:
Smoke, Sanity, Positive, Negative, Boundary, Edge, Regression, E2E, UI validation,
API validation, Data validation, Offline/online, Permission, Session expiry,
Background/foreground, Security.
Outputs Coverage Matrix and highlights gaps.
Run from repo root: python scripts/coverage-audit.py
"""
from pathlib import Path
import re
from collections import defaultdict

PROJECT_ROOT = Path(__file__).resolve().parent.parent
SRC_TEST = PROJECT_ROOT / "src" / "test" / "java" / "com" / "automation"
OUTPUT_MATRIX = PROJECT_ROOT / "target" / "coverage-matrix.txt"
OUTPUT_GAPS = PROJECT_ROOT / "target" / "coverage-gaps.txt"

# Map: test method name pattern or class path -> coverage types
def categorize(method_name: str, class_path: str) -> set[str]:
    types = set()
    name = method_name.upper()
    path = class_path.replace("\\", "/").upper()

    # E2E
    if "E2E_" in name or "e2e" in path:
        types.add("E2E")
    # Smoke (by name or suite)
    if "SMOKE" in name or "SMOKE" in path or "EdgeCasesAndSmoke" in path or "StockDetailAndSmoke" in path:
        types.add("Smoke")
    # Positive
    if any(x in path for x in ["POSITIVE", "TRADESTEST", "NEWSTEST", "MARKETTEST", "OPINIONTEST", "ADVISORSTEST"]):
        types.add("Positive")
    if "TRADES_" in name or "NEWS_" in name or "MKT_" in name or "OPN_" in name or "ADV_" in name or "DISC_" in name:
        types.add("Positive")
    # Negative
    if "negative" in path or "NERR_" in name or "NINP_" in name:
        types.add("Negative")
    # Boundary / Edge
    if "BOUNDARY" in name or "EDGE" in name or "OVER_LENGTH" in name or "EMPTY" in name or "LONG" in name:
        types.add("Boundary")
    if "EdgeCases" in path:
        types.add("Edge")
    # Regression
    types.add("Regression")  # all tests contribute to regression
    # UI validation
    if "VISIBLE" in name or "VERIFY" in name or "HEADER" in name or "TAB" in name or "ELEMENT" in name:
        types.add("UI validation")
    # Data validation
    if "DATA" in name or "VALUE" in name or "TEXT" in name or "VALIDATE" in name or "INPUT" in name:
        types.add("Data validation")
    # API (none detected by name; mark as gap)
    if "API" in name or "RESPONSE" in name or "HTTP" in name:
        types.add("API validation")
    # Security
    if "security" in path or "SEC_" in name or "PENETRATION" in path or "DATAPROTECTION" in path:
        types.add("Security")
    # Offline/Background
    if "OFFLINE" in name or "BACKGROUND" in name or "FOREGROUND" in name or "RESUME" in name or "SESSION" in name:
        types.add("Offline/online")
    if "PERF_" in name or "BENCH_" in name or "LOAD" in path or "Benchmarks" in path:
        types.add("Performance")

    return types


def collect_tests():
    tests_by_feature = defaultdict(lambda: defaultdict(set))  # feature -> type -> set of test ids
    test_methods = []
    for f in SRC_TEST.rglob("*.java"):
        if "BaseTest" in f.name or "Listener" in f.name or "Retry" in f.name or "RunAll" in f.name or "Verify" in f.name:
            continue
        rel = f.relative_to(SRC_TEST)
        class_path = str(rel)
        try:
            text = f.read_text(encoding="utf-8", errors="replace")
        except Exception:
            continue
        for m in re.finditer(r"@Test\s*\([^)]*\)\s*\n\s*public\s+void\s+(\w+)\s*\(", text):
            method_name = m.group(1)
            types = categorize(method_name, class_path)
            # Derive feature from package + class
            parts = rel.parts
            if len(parts) >= 2:
                feature = parts[0] + "/" + parts[-1].replace(".java", "")
            else:
                feature = rel.name.replace(".java", "")
            for t in types:
                tests_by_feature[feature][t].add(method_name)
            test_methods.append((feature, method_name, types))
    return tests_by_feature, test_methods


def main():
    tests_by_feature, test_methods = collect_tests()
    features = sorted(tests_by_feature.keys())
    all_types = ["Smoke", "Sanity", "Positive", "Negative", "Boundary", "Edge", "Regression", "E2E",
                 "UI validation", "API validation", "Data validation", "Offline/online", "Permission",
                 "Session expiry", "Background/foreground", "Security", "Performance"]

    lines = [
        "=" * 100,
        "ENTERPRISE COVERAGE MATRIX (Section 1)",
        "Feature | Smoke | Positive | Negative | Boundary | Data | API | E2E | Offline | Security | Missing?",
        "=" * 100,
        "",
    ]
    for feat in features:
        row = [feat]
        for t in ["Smoke", "Positive", "Negative", "Boundary", "Data validation", "API validation", "E2E",
                  "Offline/online", "Security"]:
            count = len(tests_by_feature[feat].get(t, set()))
            row.append("Y" if count else "-")
        # Missing: no Positive and no E2E and no Negative
        has_any = any(
            len(tests_by_feature[feat].get(t, set())) for t in ["Positive", "E2E", "Negative", "Smoke"]
        )
        row.append("MISSING" if not has_any else "")
        lines.append(" | ".join(row))
    lines.append("")
    lines.append("Legend: Y = at least one test of this type; - = none; MISSING = feature has no test coverage.")
    lines.append("")

    # Gaps
    gap_lines = [
        "--- GAPS (add tests for these) ---",
        "",
    ]
    api_count = sum(1 for _, _, types in test_methods if "API validation" in types)
    permission_count = sum(1 for _, _, types in test_methods if "Permission" in types)
    session_count = sum(1 for _, _, types in test_methods if "Session expiry" in types)
    offline_count = sum(1 for _, _, types in test_methods if "Offline/online" in types)
    boundary_count = sum(1 for _, _, types in test_methods if "Boundary" in types)
    gap_lines.append(f"API validation tests: {api_count} (recommend adding API response validation tests)")
    gap_lines.append(f"Permission handling tests: {permission_count} (recommend adding permission grant/deny)")
    gap_lines.append(f"Session expiry tests: {session_count} (recommend adding session timeout flows)")
    gap_lines.append(f"Offline/online tests: {offline_count} (recommend adding network-off/on scenarios)")
    gap_lines.append(f"Boundary value tests: {boundary_count} (recommend adding min/max length, numeric bounds)")
    gap_lines.append("")
    gap_lines.append("Auto-generate missing: empty input, invalid format, over-length, special chars, SQL simulation,")
    gap_lines.append("network drop mid-transaction, permission denial, app background during action, crash recovery, session timeout.")

    matrix_text = "\n".join(lines)
    gap_text = "\n".join(gap_lines)
    out_dir = OUTPUT_MATRIX.parent
    out_dir.mkdir(parents=True, exist_ok=True)
    OUTPUT_MATRIX.write_text(matrix_text, encoding="utf-8")
    OUTPUT_GAPS.write_text(gap_text + "\n\n" + matrix_text, encoding="utf-8")
    print(matrix_text)
    print(gap_text)
    print(f"Matrix written to: {OUTPUT_MATRIX}")
    print(f"Gaps + matrix written to: {OUTPUT_GAPS}")


if __name__ == "__main__":
    main()
