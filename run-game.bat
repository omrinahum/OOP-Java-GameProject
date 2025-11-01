@echo off
REM Quick script to compile and run Assignment 4 (Final Game)

echo Compiling Assignment 4...
cd ass4

if not exist bin mkdir bin

javac -cp "..\biuoop-1.4.jar;bin" -d bin src\*.java src\Collidables\*.java src\Game\*.java src\Geometry\*.java src\Hit\*.java src\Other\*.java src\Sprites\*.java

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
    echo Starting game...
    java -cp "bin;..\biuoop-1.4.jar" Ass4Game
) else (
    echo Compilation failed!
    pause
)
