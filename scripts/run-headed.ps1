# Run tests in HEADED mode (visible emulator/device).
# Ensure Appium server is running (e.g. appium) and an Android emulator or device is connected.

$ErrorActionPreference = "Stop"
# Script may be run from project root (.\scripts\run-headed.ps1) or from scripts folder
$ProjectRoot = if (Test-Path (Join-Path $PSScriptRoot "..\mvnw.cmd")) { (Resolve-Path (Join-Path $PSScriptRoot "..")).Path } else { $PSScriptRoot }
Set-Location $ProjectRoot

$env:HEADLESS = "false"
# Speed run: shortens long waits (e.g. 1 min -> 5 s) so the suite runs faster. Override with -DspeedRun=false for full waits.
if (($args -join ' ') -notlike '*speedRun*') { $args = @('-DspeedRun=true') + $args }
Write-Host "Running tests in HEADED mode (emulator/device will be visible)." -ForegroundColor Cyan
Write-Host "Speed run is ON (long waits shortened). Use -DspeedRun=false for full waits." -ForegroundColor Gray
Write-Host "Appium server must be running on 127.0.0.1:4723 (or set APPIUM_HOST/APPIUM_PORT)." -ForegroundColor Yellow
& .\mvnw.cmd test "-Dheadless=false" @args
