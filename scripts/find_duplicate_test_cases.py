#!/usr/bin/env python3
"""
Find test cases that have the same or near-identical content (title + steps + desired result).
Run from repo root: python scripts/find_duplicate_test_cases.py
"""
import re
from pathlib import Path
from collections import defaultdict

PROJECT_ROOT = Path(__file__).resolve().parent.parent
INPUT_MD = PROJECT_ROOT / "docs" / "E2E-MANUAL-TEST-CASES.md"

TEST_START = re.compile(r"^(\*\*)?(E2E-\d+)\s*[—–-]\s*(.+?)(\*\*)?$", re.IGNORECASE)


def normalize(t: str) -> str:
    """Lowercase, collapse whitespace, remove extra punctuation for comparison."""
    if not t:
        return ""
    t = t.lower().strip()
    t = re.sub(r"\s+", " ", t)
    t = re.sub(r"[^\w\s]", "", t)  # remove punctuation
    return t


def parse_all_cases(lines: list[str]) -> list[dict]:
    """Parse markdown lines into list of {id, title, steps, desired, start_line, end_line}."""
    cases = []
    i = 0
    while i < len(lines):
        m = TEST_START.match(lines[i].strip())
        if m:
            test_id = m.group(2).strip()
            title = m.group(3).strip()
            if title.endswith("**"):
                title = title[:-2].strip()
            start_line = i + 1  # 1-based
            what_need = before_start = ""
            steps_lines = []
            desired = priority = ""
            j = i + 1
            while j < len(lines):
                cur = lines[j]
                stripped = cur.strip()
                if stripped == "---":
                    break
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
                        j += 1
                        while j < len(lines):
                            next_line = lines[j]
                            if next_line.strip() == "---":
                                break
                            if next_line.strip().startswith("- ") and not next_line.strip().startswith("-  "):
                                break
                            steps_lines.append(next_line.rstrip())
                            j += 1
                        j -= 1
                j += 1
            steps_text = " ".join(steps_lines).strip()
            end_line = j + 1
            cases.append({
                "id": test_id,
                "title": title,
                "steps": steps_text,
                "desired": desired,
                "start_line": start_line,
                "end_line": end_line,
                "raw_block_start": i,
                "raw_block_end": j,
            })
        i += 1
    return cases


def main():
    text = INPUT_MD.read_text(encoding="utf-8")
    lines = text.split("\n")
    cases = parse_all_cases(lines)

    # Fingerprint: normalized title + steps + desired (truncate very long to catch same intent)
    def fingerprint(c):
        s = normalize(c["title"]) + " " + normalize(c["steps"]) + " " + normalize(c["desired"])
        return s[:800]  # first 800 chars of normalized content

    fp_to_cases = defaultdict(list)
    for c in cases:
        fp_to_cases[fingerprint(c)].append(c)

    # Also check title-only duplicates (same title, maybe slightly different steps)
    title_to_cases = defaultdict(list)
    for c in cases:
        t = normalize(c["title"])
        if len(t) > 15:
            title_to_cases[t].append(c)

    duplicates_by_fp = {k: v for k, v in fp_to_cases.items() if len(v) > 1}
    duplicates_by_title = {k: v for k, v in title_to_cases.items() if len(v) > 1}

    print("=== Duplicates by identical content (title + steps + desired) ===")
    for fp, group in sorted(duplicates_by_fp.items(), key=lambda x: x[1][0]["id"]):
        ids = [c["id"] for c in group]
        tit = group[0]["title"][:60].encode("ascii", "replace").decode()
        print(f"  Same content: {ids}  --  {tit}...")
    print()

    print("=== Duplicates by same/similar title (may be different steps) ===")
    for title_norm, group in sorted(title_to_cases.items(), key=lambda x: x[1][0]["id"]):
        if len(group) <= 1:
            continue
        # Skip if already in fp duplicates
        ids = [c["id"] for c in group]
        if len(duplicates_by_fp) and fingerprint(group[0]) in duplicates_by_fp:
            continue
        print(f"  Same title: {ids}")
        for c in group:
            tit = c["title"][:70].encode("ascii", "replace").decode()
            print(f"    {c['id']} (lines {c['start_line']}-{c['end_line']}): {tit}")
    print()

    total_dup_groups = len(duplicates_by_fp)
    total_dup_cases = sum(len(g) for g in duplicates_by_fp.values())
    print(f"Total duplicate groups (identical content): {total_dup_groups}")
    print(f"Total duplicate cases to remove (keeping first of each group): {total_dup_cases - total_dup_groups}")

    # Decide which IDs to remove: for each same-title group, keep smallest E2E, remove rest
    ids_to_remove = set()
    for title_norm, group in title_to_cases.items():
        if len(group) <= 1:
            continue
        sorted_by_id = sorted(group, key=lambda c: int(c["id"].replace("E2E-", "")))
        keep = sorted_by_id[0]["id"]
        for c in sorted_by_id[1:]:
            ids_to_remove.add(c["id"])
    print()
    print("IDs to remove (duplicates, keeping lower E2E):", sorted(ids_to_remove, key=lambda x: int(x.replace("E2E-", ""))))
    return ids_to_remove, cases, lines


def remove_duplicates_from_file(ids_to_remove: set, cases: list, lines: list) -> list:
    """Return new lines with duplicate blocks removed. Each block: from E2E-XXX line through next ---."""
    id_to_case = {c["id"]: c for c in cases}
    remove_ranges = []
    for eid in ids_to_remove:
        if eid in id_to_case:
            c = id_to_case[eid]
            remove_ranges.append((c["raw_block_start"], c["raw_block_end"]))
    remove_ranges.sort(key=lambda r: r[0], reverse=True)
    new_lines = list(lines)
    for start, end in remove_ranges:
        del new_lines[start : end + 1]
    return new_lines


if __name__ == "__main__":
    import sys
    ids_to_remove, cases, lines = main()
    if "--remove" in sys.argv and ids_to_remove:
        new_lines = remove_duplicates_from_file(ids_to_remove, cases, lines)
        INPUT_MD.write_text("\n".join(new_lines) + "\n", encoding="utf-8")
        print(f"Removed {len(ids_to_remove)} duplicate blocks from {INPUT_MD}")
    elif ids_to_remove:
        print("Run with --remove to remove these duplicates from the file.")
