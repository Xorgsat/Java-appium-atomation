#!/usr/bin/env python3
"""Insert ## section headers into E2E-NARRATIVE-PART.txt for sections 8-34."""
import re

SECTIONS = [
    (124, "## 8. Trades tab — trade cards and detail screen"),
    (139, "## 9. Market (Trending) tab"),
    (158, "## 10. News tab"),
    (173, "## 11. Opinions tab"),
    (182, "## 12. Advisors tab"),
    (191, "## 13. Notifications"),
    (203, "## 14. Search"),
    (214, "## 15. Account and settings"),
    (228, "## 16. Stock detail (Buy / Sell)"),
    (239, "## 17. Full flow and critical path (smoke)"),
    (245, "## 18. Error handling and edge cases (manual)"),
    (254, "## 19. Account and stock detail — extended"),
    (267, "## 20. Tab order and navigation"),
    (273, "## 21. Error handling — login and input"),
    (281, "## 22. Error handling — UI and behaviour"),
    (288, "## 23. Performance and stability"),
    (295, "## 24. Security and data"),
    (302, "## 25. Trades tab — extended"),
    (318, "## 26. Market tab — extended"),
    (334, "## 27. News tab — extended"),
    (346, "## 28. Opinion tab — extended"),
    (356, "## 29. Advisors tab — extended (E2E-356 to E2E-365)"),
    (366, "## 30. Notifications & Search extended (E2E-366 to E2E-380)"),
    (381, "## 31. Account, profile & stock detail extended (E2E-381 to E2E-400)"),
    (401, "## 32. Accessibility & regression (E2E-401 to E2E-418)"),
    (419, "## 33. Edge cases & final checks (E2E-419 to E2E-445)"),
    (446, "## 34. Additional manual cases — 500+ total (E2E-446 to E2E-520)"),
]

def main():
    with open("docs/E2E-NARRATIVE-PART.txt", "r", encoding="utf-8") as f:
        content = f.read()

    section_by_num = {num: header for num, header in SECTIONS}
    out_parts = []
    # Split by block start "**E2E-XXX —"
    blocks = re.split(r'(?=^\*\*E2E-\d+ —)', content, flags=re.MULTILINE)
    for block in blocks:
        block = block.strip()
        if not block:
            continue
        m = re.match(r'\*\*E2E-(\d+) —', block)
        if m:
            num = int(m.group(1))
            if num in section_by_num:
                out_parts.append("\n\n" + section_by_num[num] + "\n\n" + block)
            else:
                out_parts.append(block)
        else:
            out_parts.append(block)

    result = "\n\n".join(out_parts).strip()
    # Ensure first block doesn't start with \n\n
    if result.startswith("\n\n"):
        result = result[2:]
    result += "\n\n*E2E-501 to E2E-520: Final regression and sanity (e.g. full flow no crash, filter sequence, rotation, 10 details, 15 tab switches, locale change). Use the same format and titles from `E2E-TEST-CASES.md`.*"
    with open("docs/E2E-SECTIONS-REPLACEMENT.txt", "w", encoding="utf-8") as f:
        f.write(result)
    print("Wrote docs/E2E-SECTIONS-REPLACEMENT.txt")

if __name__ == "__main__":
    main()
