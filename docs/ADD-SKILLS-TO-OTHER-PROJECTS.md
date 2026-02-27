# Add This Project's Skills to Another Project

Use this in **another project** to install the same skills that are in this repo. Run from the **target project root** (PowerShell or Bash).

**One-time setup:** Ensure Node.js is installed so `npx` works.

---

## Option A: Run each command (recommended)

Copy and run these in the other project's folder. Use `-a cursor -y` so it targets Cursor and runs non-interactively.

```powershell
# From the other project root:
cd "path\to\your\other\project"

npx skills add https://github.com/nextlevelbuilder/ui-ux-pro-max-skill --skill ui-ux-pro-max -a cursor -y
npx skills add https://github.com/0xbigboss/claude-code --skill tamagui-best-practices -a cursor -y
npx skills add https://github.com/mapbox/mapbox-agent-skills --skill mapbox-maplibre-migration -a cursor -y
npx skills add https://github.com/davila7/claude-code-templates --skill senior-backend -a cursor -y
npx skills add https://github.com/anthropics/skills --skill frontend-design -a cursor -y
npx skills add https://github.com/supabase/agent-skills --skill supabase-postgres-best-practices -a cursor -y
npx skills add https://github.com/jimliu/baoyu-skills --skill baoyu-markdown-to-html -a cursor -y
npx skills add https://github.com/rand/cc-polymath --skill anti-slop -a cursor -y
npx skills add https://github.com/jamesrochabrun/skills --skill math-teacher -a cursor -y
npx skills add https://github.com/coreyhaines31/marketingskills --skill content-strategy -a cursor -y
npx skills add https://github.com/shubhamsaboo/awesome-llm-apps --skill content-creator -a cursor -y
npx skills add https://github.com/obra/superpowers --skill brainstorming -a cursor -y
npx skills add https://github.com/coreyhaines31/marketingskills --skill copywriting -a cursor -y
npx skills add https://github.com/coreyhaines31/marketingskills --skill programmatic-seo -a cursor -y
npx skills add https://github.com/jeffallan/claude-skills --skill devops-engineer -a cursor -y
npx skills add https://github.com/davila7/claude-code-templates --skill senior-devops -a cursor -y
```

**Note:** `senior-devops` may time out (repo is large). If it fails, clone locally then add:

```powershell
git clone --depth 1 https://github.com/davila7/claude-code-templates.git .skill-sources\claude-code-templates
npx skills add ".\.skill-sources\claude-code-templates" --skill senior-devops -a cursor -y
```

---

## Option B: Single prompt to give an AI / Cursor in the other project

Paste this into Chat in the **other** project:

```
Install these Cursor skills in this project using npx skills add, with -a cursor -y for each. Run them from this project root.

1. ui-ux-pro-max from https://github.com/nextlevelbuilder/ui-ux-pro-max-skill
2. tamagui-best-practices from https://github.com/0xbigboss/claude-code
3. mapbox-maplibre-migration from https://github.com/mapbox/mapbox-agent-skills
4. senior-backend from https://github.com/davila7/claude-code-templates
5. frontend-design from https://github.com/anthropics/skills
6. supabase-postgres-best-practices from https://github.com/supabase/agent-skills
7. baoyu-markdown-to-html from https://github.com/jimliu/baoyu-skills
8. anti-slop from https://github.com/rand/cc-polymath
9. math-teacher from https://github.com/jamesrochabrun/skills
10. content-strategy from https://github.com/coreyhaines31/marketingskills
11. content-creator from https://github.com/shubhamsaboo/awesome-llm-apps
12. brainstorming from https://github.com/obra/superpowers
13. copywriting from https://github.com/coreyhaines31/marketingskills
14. programmatic-seo from https://github.com/coreyhaines31/marketingskills
15. devops-engineer from https://github.com/jeffallan/claude-skills
16. senior-devops from https://github.com/davila7/claude-code-templates (if the clone times out, use a local clone and add from path)
```

---

## Skills not from public repos (project-specific)

These are in this project but **do not** have a single public `npx skills add` source in this list; add them manually if you want them elsewhere:

- **appium** – Appium mobile testing
- **cursor-best-practices** – Cursor workflows
- **cursor-docs** – Cursor documentation
- **flutter-expert** – Flutter 3+ / Dart
- **flutter-testing** – Flutter tests
- **mobile-app-testing** – Mobile test strategies
- **qa-test-planner** – Test plans / cases
- **senior-qa** – QA and test automation

To reuse them: copy the folder from this project’s `.cursor/skills/<name>` into the other project’s `.cursor/skills/` (and optionally `.agents/skills/` if you use that).
