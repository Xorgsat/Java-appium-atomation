# Axon code intelligence – setup

[Axon](https://github.com/harshkedia177/axon) is configured as an MCP server in `.cursor/mcp.json`, using the project’s **Python 3.12** venv at `.venv-axon/`.

## Already done

- **Python 3.12** installed (winget)
- **Venv** `.venv-axon/` created with `axoniq` installed
- **Index** run once: `axon analyze .` (re-run after big changes if you want a fresh index)
- **Cursor MCP** points to `.venv-axon\Scripts\axon.exe` with `serve --watch`

## Use in Cursor

1. **Reload Cursor** (e.g. **Developer: Reload Window**) so the Axon MCP server starts.
2. The Axon MCP runs `axon serve --watch`, so the graph stays updated as you edit.

## Manual commands (optional)

From the project root, with the venv:

```powershell
.\.venv-axon\Scripts\Activate.ps1
axon analyze .        # re-index
axon status          # index status
axon query "login"   # search symbols
axon serve --watch   # MCP server with live re-index
```

## Verification

From the project root:

```powershell
.\.venv-axon\Scripts\axon.exe status
```

You should see index stats (e.g. Files, Symbols, Relationships). To run a query, **only one process** can use the Kuzu DB at a time:

- If **Cursor MCP** is running (`axon serve --watch`), do **not** run `axon analyze .` or `axon query` in the same project from a terminal (you’ll get “Could not set lock on file”).
- To use the CLI: close Cursor or disable the Axon MCP, then run `axon analyze .` (if needed) and `axon query "something"`.

---

**Note:** Axon needs Python 3.11 or 3.12 (e.g. `kuzu` has no wheel for 3.14). This project uses the `.venv-axon` venv.
