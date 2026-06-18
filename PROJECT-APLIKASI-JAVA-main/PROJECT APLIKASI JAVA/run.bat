@echo off
chcp 65001 >nul
cd /d "%~dp0"

REM Compile ke folder classes/
if exist classes rd /s /q classes
mkdir classes
echo [INFO] Mengkompilasi ulang semua file Java...
javac -cp "lib/*" -d classes *.java com\formdev\flatlaf\*.java
if errorlevel 1 (
    echo.
    echo [ERROR] Gagal compile. Periksa error di atas.
    pause
    exit /b 1
)
echo [OK] Kompilasi selesai.

REM Jalankan dengan classpath yang benar: classes + semua library di lib/
echo.
echo [INFO] Menjalankan aplikasi...
java -cp "classes;lib/*" LoginFrame
pause
