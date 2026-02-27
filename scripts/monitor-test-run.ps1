# Monitor test run: capture terminal/output and every 300s scan for issues (FAIL, Exception, etc.).
# Writes findings to debug/monitor-findings.txt.
#
# Usage:
#   Option A - Monitor an existing log/terminal file (e.g. copy from Cursor terminals):
#     .\scripts\monitor-test-run.ps1 -LogFile "path\to\terminal-or-log.txt"
#
#   Option B - Run tests and monitor (clears previous logs; output to terminal + logs/):
#     .\scripts\monitor-test-run.ps1 -RunTestsAndMonitor -Suite "testng-positive.xml"
#     Use -ShowOutputInTerminal (default) to see steps in the terminal.
#
#   To see steps live in terminal only (no log file): .\scripts\run-tests.ps1 -Suite "testng-positive.xml"
#
#   Option C - Monitor Cursor terminals folder (picks newest .txt), poll every 300s:
#     .\scripts\monitor-test-run.ps1 -TerminalsDir "C:\Users\Abcom\.cursor\projects\c-Satyam-app-test-Copy\terminals"
#
# Common: -IntervalSeconds 300 (default). Use -IntervalSeconds 60 for faster checks.
# Press Ctrl+C to stop.

param(
    [string]$LogFile = "",
    [string]$TerminalsDir = "",
    [switch]$RunTestsAndMonitor,
    [string]$Suite = "testng-positive.xml",
    [int]$IntervalSeconds = 300,
    [switch]$ShowOutputInTerminal = $true
)

$ErrorActionPreference = "Continue"
$ProjectRoot = if ($PSScriptRoot) { Resolve-Path (Join-Path $PSScriptRoot "..") } else { Get-Location }
Set-Location $ProjectRoot

$FindingsPath = "debug\monitor-findings.txt"
$LogCapturePath = "logs\test-run.log"
$IssuePatterns = @(
    "FAIL", "FAILED", "FAILURE",
    "Exception",
    "Error communicating",
    "AssertionError",
    "SessionNotCreated",
    "Failed to reach",
    "TEST_FAIL",
    "Driver not initialized",
    "instrumentation process is not running",
    "ensureAppRunning check failed",
    "Dashboard.*not found",
    "Could not start a new session",
    "BUILD FAILURE"
)

function Ensure-Dirs {
    New-Item -ItemType Directory -Force -Path "debug" | Out-Null
    New-Item -ItemType Directory -Force -Path "logs"   | Out-Null
}

function Get-LogContent {
    param([string]$Path, [string]$Path2 = "")
    $all = @()
    foreach ($p in @($Path, $Path2)) {
        if (-not $p -or -not (Test-Path $p)) { continue }
        try {
            $all += Get-Content -Path $p -Tail 3000 -ErrorAction SilentlyContinue
        } catch { }
    }
    return $all
}

function Get-TargetLogPath {
    if ($LogFile -and (Test-Path $LogFile)) { return $LogFile }
    if ($TerminalsDir -and (Test-Path $TerminalsDir)) {
        $newest = Get-ChildItem -Path $TerminalsDir -Filter "*.txt" -ErrorAction SilentlyContinue |
            Sort-Object LastWriteTime -Descending | Select-Object -First 1
        if ($newest) { return $newest.FullName }
    }
    if (Test-Path $LogCapturePath) { return (Resolve-Path $LogCapturePath).Path }
    return $null
}

function Find-Issues {
    param([string[]]$Lines)
    $regex = ($IssuePatterns | ForEach-Object { [regex]::Escape($_) }) -join "|"
    $pattern = [regex]"(?i)$regex"
    $found = @()
    foreach ($line in $Lines) {
        if ($line -match $pattern) { $found += $line }
    }
    return $found
}

function Write-Findings {
    param([string]$TargetPath, [string[]]$Lines, [string]$CheckTime)
    $issues = Find-Issues -Lines $Lines
    if ($issues.Count -eq 0) { return }
    Ensure-Dirs
    $sep = "=" * 80
    $block = @"
$sep
Check: $CheckTime  |  Log: $TargetPath  |  Issue lines: $($issues.Count)
$sep
$($issues -join "`n")
"@
    Add-Content -Path $FindingsPath -Value $block
    Write-Host "[MONITOR] $($issues.Count) issue line(s) found -> $FindingsPath" -ForegroundColor Yellow
}

# ----- Main -----
Ensure-Dirs

if ($RunTestsAndMonitor) {
    $stdOut = (Join-Path $ProjectRoot "logs\test-stdout.log")
    $stdErr = (Join-Path $ProjectRoot "logs\test-stderr.log")
    Ensure-Dirs
    # Clear previous run logs so this run's output is fresh
    if (Test-Path $stdOut) { Remove-Item $stdOut -Force }
    if (Test-Path $stdErr) { Remove-Item $stdErr -Force }
    if ($ShowOutputInTerminal) {
        Write-Host "Starting test run (suite=$Suite). Steps will appear below (also logged to $stdOut)." -ForegroundColor Cyan
        # Run Maven in foreground; tee to file. (SLF4J warning removed by slf4j-simple in pom.xml.)
        & .\mvnw.cmd test "-Dsuite=$Suite" 2>&1 | Tee-Object -FilePath $stdOut
        $mavenExitCode = $LASTEXITCODE
        $TargetPath = $stdOut
        $script:MonitorStderrPath = $null
        $script:MonitorProc = $null
        $script:BuildDoneAfterRun = $true
        # One-time scan of log after run
        $checkTime = Get-Date -Format "yyyy-MM-dd HH:mm:ss"
        $content = Get-LogContent -Path $TargetPath -Path2 $stdErr
        Write-Findings -TargetPath $TargetPath -Lines $content -CheckTime $checkTime
        Write-Host "Test run finished (exit $mavenExitCode). Findings (if any): $FindingsPath" -ForegroundColor Gray
        exit $mavenExitCode
    } else {
        Write-Host "Starting test run (suite=$Suite). Output -> $stdOut + $stdErr" -ForegroundColor Cyan
        $proc = Start-Process -FilePath ".\mvnw.cmd" -ArgumentList "test", "-Dsuite=$Suite" -WorkingDirectory $ProjectRoot `
            -NoNewWindow -PassThru -RedirectStandardOutput $stdOut -RedirectStandardError $stdErr
        Start-Sleep -Seconds 20
        $TargetPath = $stdOut
        $script:MonitorStderrPath = $stdErr
        $script:MonitorProc = $proc
        $script:BuildDoneAfterRun = $false
    }
} else {
    $TargetPath = Get-TargetLogPath
    if (-not $TargetPath) {
        Write-Host "No log file to monitor. Use -LogFile <path> or -TerminalsDir <path> or -RunTestsAndMonitor." -ForegroundColor Red
        exit 1
    }
    Write-Host "Monitoring: $TargetPath  (every ${IntervalSeconds}s). Findings -> $FindingsPath" -ForegroundColor Cyan
}

$lastSize = 0
$buildDone = $false

try {
    while ($true) {
        Start-Sleep -Seconds $IntervalSeconds
        $checkTime = Get-Date -Format "yyyy-MM-dd HH:mm:ss"
        $content = if ($script:MonitorStderrPath) {
            Get-LogContent -Path $TargetPath -Path2 $script:MonitorStderrPath
        } else {
            Get-LogContent -Path $TargetPath
        }

        if ($RunTestsAndMonitor -and $script:MonitorProc -and -not $script:MonitorProc.HasExited) {
            # still running
        } elseif ($RunTestsAndMonitor -and $script:MonitorProc) {
            $buildDone = $true
            Write-Host "[MONITOR] Test process completed (exit $($script:MonitorProc.ExitCode))." -ForegroundColor Green
        }
        if ($content -match "BUILD SUCCESS|BUILD FAILURE") { $buildDone = $true }

        Write-Findings -TargetPath $TargetPath -Lines $content -CheckTime $checkTime

        if ($buildDone -and $RunTestsAndMonitor) {
            Write-Host "[MONITOR] Build finished. Stopping after this check." -ForegroundColor Green
            break
        }
    }
} finally {
    $script:MonitorProc = $null
    Write-Host "Monitor stopped. Findings: $FindingsPath" -ForegroundColor Gray
}
