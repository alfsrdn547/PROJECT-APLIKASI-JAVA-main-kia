@echo off
chcp 65001 >nul
cd /d "%~dp0"

REM Compile ke folder classes/
if exist classes rd /s /q classes
mkdir classes
echo [INFO] Mengkompilasi ulang semua file Java...
javac -cp "lib/*" -d classes *.java
if errorlevel 1 (
    echo.
    echo [ERROR] Gagal compile. Periksa error di atas.
    pause
    exit /b 1
)
echo [OK] Kompilasi selesai.

REM Jalankan dengan classpath yang benar.
REM FlatLaf asli HARUS di depan (di classpath) agar tidak ditimpa oleh stub.
REM Sekarang stub sudah dihapus, sehingga cukup gunakan lib/*;classes.
echo.
echo [INFO] Menjalankan aplikasi...
java -cp "lib/*;classes" LoginFrame
pause
