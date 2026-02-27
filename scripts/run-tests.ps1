# Run tests with all output in the terminal (no log redirect).
# Use this when you want to see every step live in the terminal.
# Previous logs in logs\ are not cleared; use monitor-test-run.ps1 -RunTestsAndMonitor to clear and tee to file.

param(
    [string]$Suite = "testng-positive.xml"
)

$ErrorActionPreference = "Continue"
$ProjectRoot = if ($PSScriptRoot) { Resolve-Path (Join-Path $PSScriptRoot "..") } else { Get-Location }
Set-Location $ProjectRoot

Write-Host "Running tests (suite=$Suite). Output below." -ForegroundColor Cyan
& .\mvnw.cmd test "-Dsuite=$Suite"
exit $LASTEXITCODE
