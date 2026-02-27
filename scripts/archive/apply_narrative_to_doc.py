#!/usr/bin/env python3
"""Replace table sections 8-34 in E2E-MANUAL-TEST-CASES.md with narrative content."""
def main():
    with open("docs/E2E-MANUAL-TEST-CASES.md", "r", encoding="utf-8") as f:
        lines = f.readlines()

    with open("docs/E2E-SECTIONS-REPLACEMENT.txt", "r", encoding="utf-8") as f:
        replacement = f.read()

    # Find start of section 8 (inclusive: we keep everything before this)
    start_idx = None
    for i, line in enumerate(lines):
        if line.strip() == "## 8. Trades tab — trade cards and detail screen":
            start_idx = i
            break
    if start_idx is None:
        print("Could not find ## 8. in doc")
        return

    # Find the line "*E2E-501 to E2E-520..." then the "---" and "## Summary" block
    end_idx = None
    for i in range(start_idx, len(lines)):
        if "E2E-501 to E2E-520" in lines[i]:
            end_idx = i
            break
    if end_idx is None:
        print("Could not find E2E-501 line")
        return

    # Keep from (end_idx + 1) to end: the blank line, "---", "## Summary for manual testers", etc.
    tail_start = end_idx + 1
    new_content = "".join(lines[:start_idx]) + replacement + "\n\n" + "".join(lines[tail_start:])

    with open("docs/E2E-MANUAL-TEST-CASES.md", "w", encoding="utf-8") as f:
        f.write(new_content)
    print("Updated docs/E2E-MANUAL-TEST-CASES.md with narrative format for sections 8-34.")

if __name__ == "__main__":
    main()
