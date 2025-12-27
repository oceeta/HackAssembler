@echo off
setlocal

set SOURCE_DIR=src
set BIN_DIR=bin

if not exist %BIN_DIR% (
    mkdir %BIN_DIR%
)

echo Compiling Hack Assembler...
javac -d %BIN_DIR% %SOURCE_DIR%\*.java

if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Compilation failed. Please check your Java installation.
    pause
    exit /b %ERRORLEVEL%
)

if "%~1"=="" (
    echo [SUCCESS] Compilation complete.
    echo Usage: run.bat path\to\yourfile.asm
) else (
    echo Running Assembler on %1...
    java -cp %BIN_DIR% Assembler %1
)

endlocal