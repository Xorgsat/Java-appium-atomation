#!/usr/bin/env python3
r"""
After running tests (especially in headed mode), use this script to:
- List all screenshots and element dumps produced
- Summarize what to test (elements found per screen) and suggest how to increase coverage

Run from repo root:
  python scripts/coverage-from-screenshots-and-elements.py

Requires: screenshots/ and element_dumps/ from a test run (e.g. run-headed.ps1 then mvnw.cmd test).
"""
from pathlib import Path
from collections import defaultdict

PROJECT_ROOT = Path(__file__).resolve().parent.parent
SCREENSHOTS_DIR = PROJECT_ROOT / "screenshots"
ELEMENT_DUMPS_DIR = PROJECT_ROOT / "element_dumps"
OUTPUT_REPORT = PROJECT_ROOT / "target" / "coverage-expansion-report.txt"


def collect_by_class(screenshots_dir: Path, element_dumps_dir: Path) -> tuple[dict, dict]:
    by_class_screens = defaultdict(list)
    by_class_elements = defaultdict(list)
    if screenshots_dir.is_dir():
        for f in screenshots_dir.rglob("*.png"):
            rel = f.relative_to(screenshots_dir)
            if len(rel.parts) >= 2:
                class_name = rel.parts[0]
                by_class_screens[class_name].append(rel.name)
            else:
                by_class_screens[""].append(rel.name)
    if element_dumps_dir.is_dir():
        for f in element_dumps_dir.rglob("*_elements.txt"):
            rel = f.relative_to(element_dumps_dir)
            if len(rel.parts) >= 2:
                class_name = rel.parts[0]
                by_class_elements[class_name].append(rel.name)
            else:
                by_class_elements[""].append(rel.name)
    return dict(by_class_screens), dict(by_class_elements)


def count_elements_in_file(path: Path) -> int:
    try:
        text = path.read_text(encoding="utf-8", errors="replace")
        return sum(1 for line in text.splitlines() if line.strip() and not line.strip().startswith("#") and "=" in line)
    except Exception:
        return 0


def main():
    screens_by_class, elements_by_class = collect_by_class(SCREENSHOTS_DIR, ELEMENT_DUMPS_DIR)
    all_classes = sorted(set(screens_by_class) | set(elements_by_class) - {""})
    if not all_classes:
        print("No screenshots or element dumps found. Run tests first (e.g. .\\scripts\\run-headed.ps1 then .\\mvnw.cmd test).")
        print("  screenshots/  ->", SCREENSHOTS_DIR)
        print("  element_dumps/ ->", ELEMENT_DUMPS_DIR)
        return

    lines = [
        "=" * 70,
        "Coverage expansion report: Screenshots + elements found",
        "=" * 70,
        "",
        "Use this to know what to test and increase coverage:",
        "1. Open screenshots/<Class>/ to see the UI after each test.",
        "2. Open element_dumps/<Class>/*_elements.txt to see all elements on that screen.",
        "3. Add assertions for elements that are visible but not yet asserted.",
        "4. Add new test methods for flows/screens that have no test yet.",
        "",
        "--- Summary by test class ---",
        "",
    ]
    total_screens = 0
    total_element_files = 0
    total_elements = 0
    for cls in all_classes:
        screens = screens_by_class.get(cls, [])
        elem_files = elements_by_class.get(cls, [])
        total_screens += len(screens)
        total_element_files += len(elem_files)
        lines.append(f"  {cls}")
        lines.append(f"    Screenshots: {len(screens)}  ->  screenshots/{cls}/")
        lines.append(f"    Element dumps: {len(elem_files)}  ->  element_dumps/{cls}/")
        elem_count = 0
        for ef in elem_files[:5]:  # sample first 5
            p = ELEMENT_DUMPS_DIR / cls / ef if cls else ELEMENT_DUMPS_DIR / ef
            elem_count += count_elements_in_file(p)
        if len(elem_files) > 5:
            for ef in elem_files[5:]:
                p = ELEMENT_DUMPS_DIR / cls / ef if cls else ELEMENT_DUMPS_DIR / ef
                elem_count += count_elements_in_file(p)
        total_elements += elem_count
        lines.append(f"    Total element entries (all dumps): {elem_count}")
        lines.append("")
    lines.extend([
        "--- How to increase coverage ---",
        "",
        "1. For each test class folder in screenshots/ and element_dumps/:",
        "   - Open the corresponding *_elements.txt file for a test.",
        "   - Compare with your page objects (e.g. MainNavPage, StockDetailsPage):",
        "     - If an element appears in the dump but has no selector in the page object, add it.",
        "     - If a test does not assert that element, add Assert.assertTrue(Actions.isDisplayed(...)).",
        "2. For FAIL screenshots: fix locators or steps so the test reaches the expected screen.",
        "3. For new screens/flows visible in screenshots but with no test: add a new @Test that navigates and asserts key elements.",
        "",
        "--- Paths ---",
        "",
        f"  Screenshots:   {SCREENSHOTS_DIR}",
        f"  Element dumps: {ELEMENT_DUMPS_DIR}",
        f"  Extent report: {PROJECT_ROOT / 'target' / 'extent-report.html'}",
        "",
    ])
    report_text = "\n".join(lines)
    print(report_text)
    OUTPUT_REPORT.parent.mkdir(parents=True, exist_ok=True)
    OUTPUT_REPORT.write_text(report_text, encoding="utf-8")
    print(f"Report also written to: {OUTPUT_REPORT}")


if __name__ == "__main__":
    main()
