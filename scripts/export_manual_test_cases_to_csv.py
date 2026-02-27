#!/usr/bin/env python3
"""
Export E2E manual test cases from E2E-MANUAL-TEST-CASES.md to a CSV file for Excel.
Run from repo root: python scripts/export_manual_test_cases_to_csv.py
Output: docs/E2E-MANUAL-TEST-CASES.csv
"""
import csv
import re
from pathlib import Path

PROJECT_ROOT = Path(__file__).resolve().parent.parent
INPUT_MD = PROJECT_ROOT / "docs" / "E2E-MANUAL-TEST-CASES.md"
OUTPUT_CSV = PROJECT_ROOT / "docs" / "E2E-MANUAL-TEST-CASES.csv"

# Match start of a test case: E2E-001 — Title (optional ** around it)
TEST_START = re.compile(r"^(\*\*)?(E2E-\d+)\s*[—–-]\s*(.+?)(\*\*)?$", re.IGNORECASE)
# Match section header: ## 1. App launch ... or ## Mobile-specific ...
SECTION_HEADER = re.compile(r"^##\s+(.+)$")

# Short area names for Excel (section header -> Area)
def section_to_area(section: str) -> str:
    s = section.strip()
    # Remove trailing (E2E-xxx to E2E-yyy) or similar
    s = re.sub(r"\s*\(E2E-\d+\s*to\s*E2E-\d+\)\s*.*$", "", s, flags=re.IGNORECASE).strip()
    s = re.sub(r"\s*—\s*placed at top.*$", "", s, flags=re.IGNORECASE).strip()
    # Map to short area names
    lower = s.lower()
    if "mobile-specific" in lower or "mobile specific" in lower:
        return "Mobile"
    if "app launch" in lower or "installation" in lower:
        return "App launch"
    if "onboarding" in lower:
        return "Onboarding"
    if "login" in lower and "phone" in lower or "otp" in lower:
        return "Auth / Login"
    if "profile setup" in lower or "profile setup" in lower:
        return "Profile"
    if "account created" in lower or "dashboard" in lower:
        return "Dashboard"
    if "trades tab" in lower and "extended" not in lower:
        return "Trades"
    if "market" in lower and "extended" not in lower:
        return "Market"
    if "news tab" in lower and "extended" not in lower:
        return "News"
    if "opinion" in lower and "extended" not in lower:
        return "Opinions"
    if "advisors tab" in lower and "extended" not in lower:
        return "Advisors"
    if "notifications" in lower and "search" not in lower and "extended" not in lower:
        return "Notifications"
    if "search" in lower and "extended" not in lower and "notifications" not in lower:
        return "Search"
    if "account and settings" in lower or "account," in lower:
        return "Account"
    if "stock detail" in lower:
        return "Stock detail"
    if "full flow" in lower or "critical path" in lower or "smoke" in lower:
        return "Smoke"
    if "error handling" in lower:
        return "Error handling"
    if "tab order" in lower or "navigation" in lower:
        return "Navigation"
    if "performance" in lower:
        return "Performance"
    if "security" in lower:
        return "Security"
    if "trades" in lower and "extended" in lower:
        return "Trades (extended)"
    if "market" in lower and "extended" in lower:
        return "Market (extended)"
    if "news" in lower and "extended" in lower:
        return "News (extended)"
    if "opinion" in lower and "extended" in lower:
        return "Opinions (extended)"
    if "advisors" in lower and "extended" in lower:
        return "Advisors (extended)"
    if "notifications" in lower and "search" in lower:
        return "Notifications & Search"
    if "account" in lower and "profile" in lower and "extended" in lower:
        return "Account & profile (extended)"
    if "accessibility" in lower:
        return "Accessibility"
    if "edge cases" in lower and "final" in lower:
        return "Edge cases"
    if "additional manual" in lower:
        return "Additional manual"
    if "general mobile" in lower:
        return "General mobile"
    if "final regression" in lower or "sanity" in lower:
        return "Regression"
    if "watchlist" in lower and "bookmark" in lower:
        return "Watchlist & bookmarks"
    # Fallback: use first part (e.g. "1. App launch" -> keep as is after cleanup)
    return s or "Other"


def parse_field(line: str, prefix: str) -> str | None:
    """If line starts with '- Prefix:', return the rest (stripped)."""
    line = line.strip()
    if line.startswith("- "):
        rest = line[2:].strip()
        if rest.lower().startswith(prefix.lower()):
            return rest[len(prefix) :].strip(" :")
    return None


def main():
    text = INPUT_MD.read_text(encoding="utf-8")
    lines = text.split("\n")
    rows = []
    current_area = "Other"
    i = 0
    while i < len(lines):
        line = lines[i]
        # Track section headers (area)
        section_m = SECTION_HEADER.match(line.strip())
        if section_m:
            raw = section_m.group(1).strip()
            if "how to use" not in raw.lower() and "summary" not in raw.lower():
                current_area = section_to_area(raw)
        # Start of test case: E2E-NNN — Title
        m = TEST_START.match(line.strip())
        if m:
            test_id = m.group(2).strip()  # E2E-001
            title = m.group(3).strip()
            if title.endswith("**"):
                title = title[:-2].strip()
            what_need = ""
            before_start = ""
            steps_lines = []
            desired = ""
            priority = ""
            i += 1
            while i < len(lines):
                cur = lines[i]
                stripped = cur.strip()
                if stripped == "---":
                    break
                # Next test case
                if TEST_START.match(stripped):
                    break
                if stripped.startswith("- "):
                    rest = stripped[2:].strip()
                    if rest.lower().startswith("what you need"):
                        what_need = rest.split(":", 1)[-1].strip()
                    elif rest.lower().startswith("before you start"):
                        before_start = rest.split(":", 1)[-1].strip()
                    elif rest.lower().startswith("desired result"):
                        desired = rest.split(":", 1)[-1].strip()
                    elif rest.lower().startswith("priority"):
                        priority = rest.split(":", 1)[-1].strip()
                    elif rest.lower().startswith("steps"):
                        # Steps: collect until next "- " at line start (or ---)
                        i += 1
                        while i < len(lines):
                            next_line = lines[i]
                            if next_line.strip() == "---":
                                break
                            if next_line.strip().startswith("- ") and not next_line.strip().startswith("-  "):
                                # New bullet field (Steps lines are "  1. " so start with space)
                                break
                            steps_lines.append(next_line.rstrip())
                            i += 1
                        i -= 1  # back so next iteration advances to same line
                i += 1
            steps_text = "\n".join(steps_lines).strip()
            rows.append(
                {
                    "ID": test_id,
                    "Area": current_area,
                    "Title": title,
                    "What you need": what_need,
                    "Before you start": before_start,
                    "Steps": steps_text,
                    "Desired result": desired,
                    "Priority": priority,
                }
            )
        i += 1

    # Write CSV (Excel-friendly: UTF-8 with BOM for Excel to detect encoding)
    fieldnames = ["ID", "Area", "Title", "What you need", "Before you start", "Steps", "Desired result", "Priority"]
    with open(OUTPUT_CSV, "w", newline="", encoding="utf-8-sig") as f:
        writer = csv.DictWriter(f, fieldnames=fieldnames, quoting=csv.QUOTE_MINIMAL)
        writer.writeheader()
        writer.writerows(rows)

    print(f"Wrote {len(rows)} test cases to {OUTPUT_CSV}")
    return len(rows)


if __name__ == "__main__":
    main()
