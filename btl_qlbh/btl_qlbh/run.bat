@echo off
echo ========================================
echo He thong quan ly ban hang
echo ========================================
echo.

echo Dang bien dich...
cd src
javac model/*.java dao/*.java gui/*.java Main.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo Bien dich thanh cong!
    echo Dang chay ung dung...
    echo.
    cd ..
    java -cp src Main
) else (
    echo.
    echo Bien dich that bai! Vui long kiem tra loi.
    pause
)
