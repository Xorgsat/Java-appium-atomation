@echo off
REM Run all test suites (positive, e2e, negative) via Maven Wrapper.
REM Requires: Appium server running, emulator/device with app installed.
REM Usage: run-all-tests.cmd [negative^|e2e^|positive^|all]
REM Set NO_RESET=0 to do full app reset each session (default NO_RESET=1 for stability).

if "%NO_RESET%"=="" set NO_RESET=1
set SUITE=%~1
if "%SUITE%"=="" set SUITE=all

set RESET_ARG=
if "%NO_RESET%"=="1" set RESET_ARG=-DnoReset=true

if "%SUITE%"=="negative" (
    echo Running NEGATIVE suite...
    call mvnw.cmd test -Dsuite=testng-negative.xml %RESET_ARG%
    goto :eof
)
if "%SUITE%"=="e2e" (
    echo Running E2E suite...
    call mvnw.cmd test -Dsuite=testng-e2e.xml %RESET_ARG%
    goto :eof
)
if "%SUITE%"=="positive" (
    echo Running POSITIVE + E2E suite... NO_RESET=%NO_RESET%
    call mvnw.cmd test -Dsuite=testng-positive.xml %RESET_ARG%
    goto :eof
)
if "%SUITE%"=="all" (
    echo Running FULL suite - testng.xml: positive, negative, performance, security...
    call mvnw.cmd test -Dsuite=testng.xml %RESET_ARG%
    goto :eof
)

echo Unknown option: %SUITE%
echo Usage: run-all-tests.cmd [negative^|e2e^|positive^|all]
exit /b 1
