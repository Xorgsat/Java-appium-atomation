#!/usr/bin/env python3
"""
Enterprise Section 7: Element Coverage Engine.
Using element_dumps: build Element Interaction Map per screen (test class),
identify untested interactive elements, compute Element Coverage %.
Element Coverage % = (Unique Elements Interacted / Total Unique Elements Logged) * 100
Run from repo root: python scripts/element-coverage-engine.py
"""
from pathlib import Path
import re
from collections import defaultdict

PROJECT_ROOT = Path(__file__).resolve().parent.parent
ELEMENT_DUMPS_DIR = PROJECT_ROOT / "element_dumps"
SRC = PROJECT_ROOT / "src"
OUTPUT = PROJECT_ROOT / "target" / "element-coverage-report.txt"


def extract_selectors_from_java():
    """Find all page selector constants and selector strings used in tests (interacted elements)."""
    interacted = set()
    for f in SRC.rglob("*.java"):
        try:
            text = f.read_text(encoding="utf-8", errors="replace")
        except Exception:
            continue
        # MainNavPage.tradesTab, LoginPage.phoneField, "~Get OTP", etc.
        for m in re.finditer(r'([A-Za-z]+Page\.[a-zA-Z_]+|"[~/\w].*?")', text):
            s = m.group(1).strip('"')
            if s and not s.startswith("//") or "content-desc" in s or "resource-id" in s:
                interacted.add(s)
        for m in re.finditer(r'"(~[^"]+)"', text):
            interacted.add(m.group(1))
        for m in re.finditer(r'"(//[^"]+)"', text):
            interacted.add(m.group(1))
    return interacted


def collect_elements_from_dumps():
    """Per-class (screen) set of element lines (content-desc=, resource-id=, text=)."""
    by_class = defaultdict(set)
    if not ELEMENT_DUMPS_DIR.is_dir():
        return dict(by_class)
    for f in ELEMENT_DUMPS_DIR.rglob("*_elements.txt"):
        try:
            for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
                line = line.strip()
                if line and not line.startswith("#") and "=" in line:
                    class_folder = f.parent.name if f.parent != ELEMENT_DUMPS_DIR else ""
                    by_class[class_folder or "root"].add(line)
        except Exception:
            continue
    return dict(by_class)


def main():
    interacted = extract_selectors_from_java()
    by_class = collect_elements_from_dumps()
    total_unique = set()
    for s in by_class.values():
        total_unique |= s
    total_elements = len(total_unique)
    # Interacted: we approximate by selector count (selectors used in code vs elements in dumps)
    # "Interacted" in dumps = we don't have direct "this element was tapped" in dumps; use selector set size as proxy
    interacted_count = len(interacted)
    element_coverage_pct = round(100.0 * min(interacted_count, total_elements) / max(total_elements, 1), 1) if total_elements else 0

    lines = [
        "=" * 70,
        "ELEMENT COVERAGE ENGINE (Section 7)",
        "=" * 70,
        "",
        f"Total unique elements (from dumps): {total_elements}",
        f"Selectors / page constants used in code (proxy for interacted): {interacted_count}",
        f"Element Coverage % (approx): {element_coverage_pct}",
        "",
        "--- Per-screen element count ---",
        "",
    ]
    for cls in sorted(by_class.keys()):
        lines.append(f"  {cls}: {len(by_class[cls])} unique elements")
    lines.extend([
        "",
        "To increase: add tests that tap/assert each element listed in element_dumps/<Class>/*_elements.txt.",
        "Auto-generate missing interaction tests for elements that appear in dumps but have no selector in page objects.",
        "",
    ])
    text = "\n".join(lines)
    OUTPUT.parent.mkdir(parents=True, exist_ok=True)
    OUTPUT.write_text(text, encoding="utf-8")
    print(text)
    print(f"Report written to: {OUTPUT}")


if __name__ == "__main__":
    main()
