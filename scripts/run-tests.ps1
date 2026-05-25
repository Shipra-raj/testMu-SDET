# Run Selenium+Java tests from project root (same folder as pom.xml)
# Usage: right-click -> Run with PowerShell, OR:  powershell -ExecutionPolicy Bypass -File .\scripts\run-tests.ps1

$ErrorActionPreference = "Stop"
$root = Split-Path -Parent $PSScriptRoot
Set-Location $root

function Find-Java {
  foreach ($cmd in @("java")) {
    $p = Get-Command $cmd -ErrorAction SilentlyContinue
    if ($p) { return $p.Source }
  }
  $candidates = @(
    "$env:JAVA_HOME\bin\java.exe",
    "$env:JDK_17\bin\java.exe",
    "C:\Program Files\Microsoft\jdk-17*\bin\java.exe",
    "C:\Program Files\Eclipse Adoptium\jdk-17*\bin\java.exe"
  )
  foreach ($g in $candidates) {
    $r = Get-Item $g -ErrorAction SilentlyContinue | Select-Object -First 1
    if ($r) { return $r.FullName }
  }
  return $null
}

function Find-Mvn {
  $p = Get-Command mvn -ErrorAction SilentlyContinue
  if ($p) { return $p.Source }
  return $null
}

$java = Find-Java
$mvn  = Find-Mvn

if (-not $java) {
  Write-Host "ERROR: java.exe not found. Install JDK 17+ and set JAVA_HOME, or use IntelliJ built-in JDK." -ForegroundColor Red
  exit 1
}
if (-not $mvn) {
  Write-Host "ERROR: mvn not found. Install Apache Maven and add it to PATH, or run tests from IntelliJ (Maven -> testmu-sdet-2-assignment -> Lifecycle -> test)." -ForegroundColor Red
  exit 1
}

Write-Host "Using Java: $java"
Write-Host "Using Maven: $mvn"
& mvn -B -e test
$code = $LASTEXITCODE

if ($code -eq 0) {
  $report = Join-Path $root "target\extent\index.html"
  if (Test-Path $report) {
    Write-Host "`nExtent report: $report" -ForegroundColor Green
    Start-Process $report
  }
}

exit $code
