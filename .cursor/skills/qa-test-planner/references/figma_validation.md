# Figma Design Validation with MCP

Guide for validating UI implementation against Figma designs using Figma MCP.

---

## Prerequisites

- Figma MCP server configured
- Access to Figma design files
- Figma URLs for components/pages

---

## Validation Workflow

**Step 1: Get Design Specs** — e.g. "Get the specifications for the primary button from Figma file at [URL]". Response: dimensions, colors, typography, spacing, border radius, states.

**Step 2: Inspect Implementation** — DevTools: computed styles, dimensions, colors (color picker), typography, interactive states.

**Step 3: Document Discrepancies** — Create test case or bug with Expected (Figma) vs Actual (Implementation) table; status PASS/FAIL; bug IDs if any.

---

## What to Validate

**Layout & Spacing:** Dimensions, padding, margins, grid, breakpoints, max-width.

**Typography:** Font family, size, weight, line height, letter spacing, color, alignment.

**Colors:** Background, text, border, shadow, gradient, opacity.

**Components:** Icons, button states, inputs, checkbox/radio, dropdown, cards.

**Interactive States:** Default, hover, active, focus, disabled, loading, error.

---

## Common Discrepancies

- Typography: wrong weight/size, missing line-height, color off
- Spacing: padding/margin not matching, grid misalignment
- Colors: hex off (#0066FF vs #0052CC), opacity/gradient wrong
- Responsive: breakpoints don't match, mobile/tablet different

---

## Test Case Template (Figma validation)

**TC-UI-XXX: [Component] Visual Validation.** **Figma Design:** [URL]. **Desktop/Tablet/Mobile:** Layout, Typography, Colors, Interactive States checklists. **Status:** PASS / FAIL / BLOCKED.

---

## Figma MCP Queries (examples)

- "Get complete specifications for [component] from Figma at [URL]"
- "Extract all button variants from the design system"
- "List typography styles defined in Figma"
- "Show all color tokens in the Figma design system"
- "What are the padding values for the card component?"
- "What are the defined breakpoints in this Figma design?"

---

## Bug Report for UI Discrepancies

**BUG-XXX: [Component] doesn't match Figma design.** Severity: Medium (UI). **Expected (from Figma)** vs **Actual (implementation)** table. **Screenshots:** Figma, Implementation, Side-by-side. **Impact:** e.g. inconsistent branding.

---

## Best Practices

**DO:** Reference specific Figma URLs; test all component states; check breakpoints; document exact values; screenshot design and implementation; test multiple browsers.

**DON'T:** Assume "it looks right"; skip hover/active states; ignore small color differences; test only one screen size; forget typography or spacing.

---

## Quick Reference

| Element | What to Check | Tool |
|---------|---------------|------|
| Colors | Hex values exact | Browser color picker |
| Spacing | Padding/margin px | DevTools computed styles |
| Typography | Font, size, weight | DevTools font panel |
| Layout | Width, height, position | DevTools box model |
| States | Hover, active, focus | Manual interaction |
| Responsive | Breakpoint behavior | DevTools device mode |
