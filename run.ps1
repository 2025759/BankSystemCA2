# Compile and run BankSystemCA2 in the terminal (Cursor / PowerShell)
$ErrorActionPreference = "Stop"
$root = $PSScriptRoot
$src = Join-Path $root "src\main\java"
$out = Join-Path $root "target\classes"

New-Item -ItemType Directory -Force -Path $out | Out-Null
Copy-Item (Join-Path $root "Applicants_Form.txt") $out -Force
Copy-Item (Join-Path $root "src\main\resources\Applicants_Form.txt") $out -Force -ErrorAction SilentlyContinue

Write-Host "Compiling..." -ForegroundColor Cyan
$sources = Get-ChildItem -Recurse $src -Filter *.java | ForEach-Object { $_.FullName }
javac -d $out @sources
if ($LASTEXITCODE -ne 0) { exit 1 }

Write-Host "Running CA_2.Main (type menu numbers when asked)..." -ForegroundColor Green
Set-Location $out
java CA_2.Main
