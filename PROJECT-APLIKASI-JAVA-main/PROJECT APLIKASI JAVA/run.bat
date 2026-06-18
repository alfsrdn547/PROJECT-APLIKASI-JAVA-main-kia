@echo off
chcp 65001 >nul
cd /d "%~dp0"

REM Compile ke folder classes/
if not exist classes mkdir classes
javac -cp "lib/*" -d classes *.java com\formdev\flatlaf\*.java
if errorlevel 1 (
    echo.
    echo [ERROR] Gagal compile. Periksa error di atas.
    pause
    exit /b 1
)

REM Jalankan dengan classpath yang benar: classes + semua library di lib/
java -cp "classes;lib/*" LoginFrame
pause
