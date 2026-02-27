---
name: cursor-docs
description: Answers questions about Cursor IDE using official documentation. Use when the user asks about Cursor features, Agent mode, Tab completion, CLI, MCP, context management, @ symbols, rules, settings, keyboard shortcuts, or Cursor documentation.
---

# Cursor Documentation

Single source of truth for Cursor IDE: point to official docs and summarize when answering Cursor-related questions.

## Official sources

- **Docs (web):** https://docs.cursor.com/
- **llms.txt (full text for LLMs):** https://docs.cursor.com/llms.txt
- **llms-full.txt:** https://docs.cursor.com/llms-full.txt

When answering Cursor questions, prefer summarizing from knowledge; for current or detailed steps, fetch `https://docs.cursor.com/llms.txt` (or the relevant docs page) and cite it.

## When to use this skill

Use when the user asks about:

- **Agent mode** – how it works, when to use it, limitations
- **Tab completion** – suggestions, acceptance, configuration
- **CLI** – Cursor CLI, terminal integration
- **MCP** – Model Context Protocol servers, configuration
- **Context** – codebase indexing, @ symbols (@codebase, @docs, @web), context limits
- **Rules** – .cursor/rules, project rules, agent behavior
- **Settings** – preferences, keybindings, model selection
- **Account** – billing, teams, enterprise

## Doc categories (for orientation)

| Category        | Topics |
|----------------|--------|
| get-started    | Installation, welcome, first steps |
| core           | Tab, Agent, Inline Edit |
| context        | Indexing, MCP, rules, @-mentions |
| integrations   | Slack, Linear, GitHub, GitLab |
| configuration  | Settings, CLI, keybindings |
| account        | Billing, teams |
| cookbook       | Examples, recipes |
| troubleshooting| FAQ, common issues |

## Answering pattern

1. **Identify** what the user is asking (feature, configuration, or “how do I…”).
2. **Answer** concisely; if you need the latest wording or steps, fetch from https://docs.cursor.com/llms.txt or the relevant docs URL.
3. **Cite** when you quote or rely on the docs (e.g. “From Cursor docs: …” or “docs.cursor.com: …”).

## Reference

For category and tag details, see [reference.md](reference.md).
