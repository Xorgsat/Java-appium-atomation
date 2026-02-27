@echo off
REM Recovery after UiAutomator2 "Process crashed" / "instrumentation cannot be initialized".
REM Stops lingering UIA2 processes and launches the app so the device is not stuck on launcher.
REM Usage: run this, then start Appium and run tests with NO_RESET=1.
REM Requires: adb on PATH (or set ANDROID_HOME) and emulator/device connected.

set ADB=adb
if defined ANDROID_HOME set ADB=%ANDROID_HOME%\platform-tools\adb.exe
set DEVICE=emulator-5554
if defined ADB_DEVICE set DEVICE=%ADB_DEVICE%

echo [Appium recovery] Stopping UiAutomator2 server processes...
"%ADB%" -s %DEVICE% shell am force-stop io.appium.uiautomator2.server 2>nul
"%ADB%" -s %DEVICE% shell am force-stop io.appium.uiautomator2.server.test 2>nul
"%ADB%" -s %DEVICE% shell am force-stop io.appium.settings 2>nul

echo [Appium recovery] Launching app com.finosauras.finosauras...
"%ADB%" -s %DEVICE% shell am start -n com.finosauras.finosauras/.MainActivity

echo [Appium recovery] Done. Start Appium and run tests with NO_RESET=1.
