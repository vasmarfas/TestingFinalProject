@echo off
REM Скрипт для установки ANDROID_HOME в Windows

echo ========================================
echo  Установка ANDROID_HOME
echo ========================================
echo.

set "SDK_PATH=C:\Users\seel2\AppData\Local\Android\Sdk"

echo Проверка наличия Android SDK...
if not exist "%SDK_PATH%" (
    echo ОШИБКА: Android SDK не найден по пути: %SDK_PATH%
    echo Пожалуйста, установите Android Studio или укажите правильный путь.
    pause
    exit /b 1
)

echo Android SDK найден: %SDK_PATH%
echo.

echo Установка переменных окружения...
setx ANDROID_HOME "%SDK_PATH%"
setx ANDROID_SDK_ROOT "%SDK_PATH%"

echo.
echo ========================================
echo ГОТОВО!
echo ========================================
echo.
echo Переменные окружения установлены:
echo   ANDROID_HOME=%SDK_PATH%
echo   ANDROID_SDK_ROOT=%SDK_PATH%
echo.
echo ВАЖНО: ПЕРЕЗАПУСТИТЕ PowerShell / CMD для применения изменений!
echo.
echo После перезапуска PowerShell выполните:
echo   echo $env:ANDROID_HOME
echo.
echo Если увидите путь к SDK, можете запускать мобильные тесты:
echo   .\run-mobile-tests.bat
echo.
pause

