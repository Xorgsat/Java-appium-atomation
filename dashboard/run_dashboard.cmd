@echo off
REM Generate report from last test run and open dashboard.
REM Run after: mvn test (or run-all-tests.cmd)
cd /d "%~dp0"
set PROJECT_ROOT=%~dp0..
python generate_report.py "%PROJECT_ROOT%"
if errorlevel 1 (
    echo Failed to generate report. Ensure tests have run and target/surefire-reports exists.
    exit /b 1
)
echo.
echo Opening dashboard (report_standalone.html)...
start "" "report_standalone.html"
