# Full diagnostic automation run: executes entire suite, captures elements + screenshots per test,
# tracks navigation and crashes, generates ExecutionRun report.
# Prerequisites: Appium server running, emulator/device with app installed.
# Usage: .\scripts\run-diagnostic.ps1

$ErrorActionPreference = "Continue"
Set-Location $PSScriptRoot\..

Write-Host "=== Diagnostic Full Suite ===" -ForegroundColor Cyan
Write-Host "Output: ExecutionRun/<RunId>/" -ForegroundColor Gray
Write-Host ""

.\mvnw.cmd test "-Dsuite=testng-diagnostic.xml"
$exitCode = $LASTEXITCODE

$runDir = Get-ChildItem -Path "ExecutionRun" -Directory -ErrorAction SilentlyContinue | Sort-Object LastWriteTime -Descending | Select-Object -First 1
if ($runDir) {
    Write-Host ""
    Write-Host "=== Diagnostic report ===" -ForegroundColor Green
    Write-Host "  ExecutionRun/$($runDir.Name)/" -ForegroundColor White
    $reportPath = Join-Path $runDir.FullName "execution_report.txt"
    if (Test-Path $reportPath) {
        Get-Content $reportPath
    }
} else {
    Write-Host "No ExecutionRun folder found (tests may not have started)." -ForegroundColor Yellow
}

exit $exitCode
