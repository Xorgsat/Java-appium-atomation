#!/usr/bin/env python3
"""
Convert table-format E2E test cases to narrative format (same as E2E-001 to E2E-095).
Reads E2E-MANUAL-TEST-CASES.md, finds all | E2E-XXX | rows, outputs narrative blocks.
"""
import re
import sys

def parse_table_line(line):
    """Parse a markdown table row into (id, title, what_need, before, steps, desired, priority)."""
    if not line.strip().startswith('|') or '| E2E-' not in line:
        return None
    parts = [p.strip() for p in line.split('|')]
    # parts[0] is empty, parts[1] is ID (e.g. "E2E-124"), parts[2] Title, [3] What you need, [4] Before, [5] Steps, [6] Desired, [7] Priority
    if len(parts) < 8:
        return None
    id_part = parts[1]
    if not re.match(r'E2E-\d+', id_part):
        return None
    return {
        'id': id_part,
        'title': parts[2],
        'what_need': parts[3],
        'before': parts[4],
        'steps': parts[5],
        'desired': parts[6],
        'priority': parts[7],
    }

def steps_to_numbered(steps_text):
    """Convert '1. Do this. 2. Do that.' into separate numbered lines."""
    text = steps_text.strip()
    # Split by "N. " so we get content after each number (handles "1. ..." at start)
    parts = re.split(r'\d+\.\s+', text)
    # parts[0] may be empty if text starts with "1. "; rest are step contents
    steps = [p.strip() for p in parts if p.strip()]
    if not steps:
        return "  1. " + text
    return "\n".join("  " + str(i) + ". " + s for i, s in enumerate(steps, 1))

def narrative_block(row):
    """Format one row as narrative (same style as E2E-001 to E2E-095)."""
    steps_formatted = steps_to_numbered(row['steps'])
    return f'''**{row['id']} — {row['title']}**

- **What you need:** {row['what_need']}
- **Before you start:** {row['before']}
- **Steps:**
{steps_formatted}
- **Desired result:** {row['desired']}
- **Priority:** {row['priority']}

---'''

def main():
    path = 'docs/E2E-MANUAL-TEST-CASES.md'
    with open(path, 'r', encoding='utf-8') as f:
        content = f.read()

    lines = content.split('\n')
    narrative_blocks = []
    for line in lines:
        row = parse_table_line(line)
        if row:
            narrative_blocks.append(narrative_block(row))

    # Output from E2E-124 onward (we already converted 96-123)
    # So output narrative for all we found - we'll replace from section 8
    out = "\n".join(narrative_blocks)
    print(f"Converted {len(narrative_blocks)} table rows to narrative format.")
    # Write to a temp file for inspection / paste
    with open('docs/E2E-NARRATIVE-PART.txt', 'w', encoding='utf-8') as f:
        f.write(out)
    print("Wrote docs/E2E-NARRATIVE-PART.txt")

if __name__ == '__main__':
    main()
