# Test Tracking Dashboard

Shows all test cases from the last Maven/TestNG run with **pass/fail/skip** status and **failure reasons**.

## Quick start

1. **Run your tests** (from project root):
   ```cmd
   run-all-tests.cmd positive
   ```
   or `mvnw.cmd test -Dsuite=testng-positive.xml`

2. **Generate report and open dashboard**:
   ```cmd
   cd dashboard
   run_dashboard.cmd
   ```
   Or manually:
   ```cmd
   python dashboard\generate_report.py
   ```
   Then open `dashboard\report_standalone.html` in your browser (double‑click or drag into Chrome/Edge).

## What it does

- **Reads** `target/surefire-reports/junitreports/TEST-*.xml` (JUnit-style XML from TestNG)
- **Enriches** failure messages from `debug/failures/*.txt` when present
- **Writes** `dashboard/report.json` and `dashboard/report_standalone.html`
- The dashboard shows:
  - Summary: total, passed, failed, skipped, duration
  - Filter buttons: show/hide Passed, Failed, Skipped
  - Table: Status, Test name, Class, Time, **Failure reason** for each test

## Files in this folder

| File | Purpose |
|------|--------|
| `generate_report.py` | Parses Surefire + debug/failures, writes `report.json` and `report_standalone.html` |
| `index.html` | Dashboard UI (loads `report.json`; use with a local server if you prefer) |
| `report.json` | Generated test run data (created by `generate_report.py`) |
| `report_standalone.html` | Same UI with data embedded; open directly in browser, no server needed |
| `run_dashboard.cmd` | Runs generator and opens `report_standalone.html` |
| `README.md` | This file |

## Viewing without run_dashboard.cmd

- **Easiest:** Open `report_standalone.html` in a browser after running `generate_report.py`.
- **With live report.json:** From the `dashboard` folder run `python -m http.server 8080`, then open `http://localhost:8080` to use `index.html` with `report.json`.

## Optional: run dashboard after every test run

From project root you can do:

```cmd
run-all-tests.cmd positive && python dashboard\generate_report.py && start dashboard\report_standalone.html
```

This runs the positive suite, generates the report, and opens the dashboard when done.
