# Compila e executa o Reciclador Urbano
$ErrorActionPreference = "Stop"
Set-Location $PSScriptRoot

$javac = Get-Command javac -ErrorAction SilentlyContinue
if (-not $javac -and (Test-Path "C:\Users\gpkva\jdk-17\bin\javac.exe")) {
    $env:Path = "C:\Users\gpkva\jdk-17\bin;" + $env:Path
}

if (-not (Get-Command javac -ErrorAction SilentlyContinue)) {
    Write-Host "javac nao encontrado. Instale um JDK e adicione ao PATH."
    exit 1
}

New-Item -ItemType Directory -Force -Path out | Out-Null
$files = (Get-ChildItem -Recurse -Filter *.java src).FullName
javac -encoding UTF-8 -d out $files
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

Write-Host "Compilacao OK. Iniciando o jogo..."
java -cp out Main
