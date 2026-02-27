#!/usr/bin/env python3
"""
Enterprise Section 11: Coverage Reporting.
Generates: Feature Coverage %, Element Coverage %, Data Coverage %, Negative Coverage %,
Regression Confidence Score, False Positive Risk Score.
Consumes: test output (screenshots, element_dumps), and optionally coverage-matrix.
Run from repo root: python scripts/enterprise-coverage-report.py
"""
from pathlib import Path
from collections import defaultdict

PROJECT_ROOT = Path(__file__).resolve().parent.parent
SCREENSHOTS_DIR = PROJECT_ROOT / "screenshots"
ELEMENT_DUMPS_DIR = PROJECT_ROOT / "element_dumps"
TARGET = PROJECT_ROOT / "target"
COVERAGE_MATRIX = TARGET / "coverage-matrix.txt"
OUTPUT_REPORT = TARGET / "enterprise-coverage-report.txt"


def count_unique_elements_in_dumps():
    """Total unique element entries across all dumps (approximation for Element Coverage denominator)."""
    seen = set()
    if not ELEMENT_DUMPS_DIR.is_dir():
        return 0
    for f in ELEMENT_DUMPS_DIR.rglob("*_elements.txt"):
        try:
            for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
                line = line.strip()
                if line and not line.startswith("#") and "=" in line:
                    seen.add(line)
        except Exception:
            continue
    return len(seen)


def count_tests_with_assertions(src_test):
    """Heuristic: tests that contain Assert. or assertTrue etc."""
    count_with = 0
    count_total = 0
    for f in src_test.rglob("*.java"):
        if "BaseTest" in f.name or "Listener" in f.name:
            continue
        try:
            text = f.read_text(encoding="utf-8", errors="replace")
        except Exception:
            continue
        methods = text.count("@Test")
        if methods == 0:
            continue
        count_total += methods
        if "Assert." in text or "assertTrue" in text or "assertFalse" in text or "assertEquals" in text:
            count_with += methods  # rough
    return count_with, count_total


def main():
    src_test = PROJECT_ROOT / "src" / "test" / "java" / "com" / "automation"
    tests_with_assert, total_tests = count_tests_with_assertions(src_test)
    unique_elements = count_unique_elements_in_dumps()
    screenshot_count = len(list(SCREENSHOTS_DIR.rglob("*.png"))) if SCREENSHOTS_DIR.is_dir() else 0
    dump_count = len(list(ELEMENT_DUMPS_DIR.rglob("*_elements.txt"))) if ELEMENT_DUMPS_DIR.is_dir() else 0

    # Feature coverage: from coverage-matrix if present
    feature_coverage_pct = 0.0
    if COVERAGE_MATRIX.exists():
        matrix_text = COVERAGE_MATRIX.read_text(encoding="utf-8", errors="replace")
        lines_with_y = sum(1 for l in matrix_text.splitlines() if "|" in l and ("Y" in l or "MISSING" in l))
        total_feature_rows = sum(1 for l in matrix_text.splitlines() if "|" in l and not l.strip().startswith("="))
        if total_feature_rows:
            features_with_any = sum(1 for l in matrix_text.splitlines() if "|" in l and "Y" in l and "MISSING" not in l)
            feature_coverage_pct = round(100.0 * features_with_any / total_feature_rows, 1) if total_feature_rows else 0

    # Element coverage: (tests that produced dumps) / (unique elements) -> interpret as "we have dumps for N tests"
    element_coverage_note = f"Unique elements in dumps: {unique_elements}. Tests with element dumps: {dump_count}."
    element_coverage_pct = round(100.0 * min(dump_count, 1) / max(unique_elements, 1), 1) if unique_elements else 0
    # More meaningful: % of tests that have both screenshot and element dump
    if total_tests:
        data_coverage_pct = round(100.0 * tests_with_assert / total_tests, 1)
    else:
        data_coverage_pct = 0.0

    negative_tests = 0
    for f in src_test.rglob("*.java"):
        if "negative" in str(f).lower() or "security" in str(f).lower():
            try:
                negative_tests += f.read_text(encoding="utf-8", errors="replace").count("@Test")
            except Exception:
                pass
    total_tests_approx = sum(
        f.read_text(encoding="utf-8", errors="replace").count("@Test")
        for f in src_test.rglob("*.java")
        if "BaseTest" not in f.name and "Listener" not in f.name
    )
    negative_coverage_pct = round(100.0 * negative_tests / total_tests_approx, 1) if total_tests_approx else 0

    regression_confidence = min(100, round(
        (feature_coverage_pct * 0.3) + (data_coverage_pct * 0.3) + (negative_coverage_pct * 0.2) + (min(100, dump_count) * 0.2), 1
    ))
    false_positive_risk = max(0, round(100 - data_coverage_pct - (negative_coverage_pct * 0.5), 1))

    report = [
        "=" * 70,
        "ENTERPRISE COVERAGE REPORT (Section 11)",
        "=" * 70,
        "",
        f"Feature Coverage %:       {feature_coverage_pct}",
        f"Element Coverage %:       {element_coverage_note} (use for expansion)",
        f"Data Coverage %:          {data_coverage_pct} (tests with assertions / total tests)",
        f"Negative Coverage %:      {negative_coverage_pct}",
        f"Regression Confidence:   {regression_confidence}",
        f"False Positive Risk:      {false_positive_risk}",
        "",
        "--- Notes ---",
        "Run coverage-audit.py first to generate coverage-matrix.txt.",
        "Element Coverage % = (Unique Elements Interacted / Total Unique Elements Logged) * 100 — compute from element_dumps vs selectors used in tests.",
        "Data Coverage % = (Validated Data Fields / Total Data Fields Present) * 100 — requires field inventory.",
        "",
    ]
    text = "\n".join(report)
    TARGET.mkdir(parents=True, exist_ok=True)
    OUTPUT_REPORT.write_text(text, encoding="utf-8")
    print(text)
    print(f"Report written to: {OUTPUT_REPORT}")


if __name__ == "__main__":
    main()
