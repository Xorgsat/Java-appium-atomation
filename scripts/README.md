# Scripts

- **archive/** — One-time Python scripts used to build `docs/E2E-MANUAL-TEST-CASES.md`. Kept for reference only; see `scripts/archive/README.md`.
- **analyze_screenshots.py** — Compare screenshots for similarity (detect stuck screens). Run from repo root: `python scripts/analyze_screenshots.py`. Requires `screenshots/` and OpenCV.
- **verify-from-screenshots.py** — After Maven test run, summarize Surefire report and recent screenshots. Run: `python scripts/verify-from-screenshots.py [surefire-dir]` (default: `target/surefire-reports`).

Tests are run with **Maven:** `.\mvnw.cmd test`.

- **appium-recover-and-launch.cmd** — After UiAutomator2 "Process crashed" or "instrumentation cannot be initialized": stops UIA2 server processes and launches the app. Run from repo root, then start Appium and run tests with `NO_RESET=1`. See `docs/APPIUM_UIA2_RECOVERY.md`.

- **monitor-test-run.ps1** — Run tests and/or monitor terminal output every N seconds; appends issue lines (FAIL, Exception, etc.) to `debug/monitor-findings.txt`.  
  - Run tests and monitor (output in `logs/`):  
    `.\scripts\monitor-test-run.ps1 -RunTestsAndMonitor -Suite "testng-positive.xml" -IntervalSeconds 300`  
  - Monitor an existing log:  
    `.\scripts\monitor-test-run.ps1 -LogFile "path\to\log.txt" -IntervalSeconds 300`  
  - Monitor Cursor terminals (newest .txt):  
    `.\scripts\monitor-test-run.ps1 -TerminalsDir "C:\Users\<you>\.cursor\projects\c-Satyam-app-test-Copy\terminals" -IntervalSeconds 300`
