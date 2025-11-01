# PowerShell script to compile and run Assignment 4 (Final Game)

Write-Host "Compiling Assignment 4..." -ForegroundColor Cyan
Set-Location ass4

if (-not (Test-Path "bin")) {
    New-Item -ItemType Directory -Path "bin" | Out-Null
}

javac -cp "..\biuoop-1.4.jar;bin" -d bin src\*.java src\Collidables\*.java src\Game\*.java src\Geometry\*.java src\Hit\*.java src\Other\*.java src\Sprites\*.java

if ($LASTEXITCODE -eq 0) {
    Write-Host "Compilation successful!" -ForegroundColor Green
    Write-Host "Starting game..." -ForegroundColor Cyan
    java -cp "bin;..\biuoop-1.4.jar" Ass4Game
} else {
    Write-Host "Compilation failed!" -ForegroundColor Red
    Read-Host "Press Enter to exit"
}
