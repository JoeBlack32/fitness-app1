@echo off
chcp 65001 > nul
echo.
echo === FitPro Quick Run ===
echo.

REM Очистка
if exist bin rmdir /s /q bin
mkdir bin

echo [1/2] Компиляция...
javac -encoding UTF-8 -d bin -cp "lib/*" src/model/*.java src/factory/*.java src/builder/*.java src/database/*.java src/ui/*.java src/Main.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ОШИБКА КОМПИЛЯЦИИ!
    pause
    exit /b 1
)

echo [2/2] Запуск...
echo.
java -Dfile.encoding=UTF-8 -cp "bin;lib/*" Main

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ОШИБКА ЗАПУСКА!
    pause
)
