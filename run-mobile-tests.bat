@echo off
REM Скрипт для запуска мобильных тестов на Windows

echo ========================================
echo  Запуск мобильных тестов Wikipedia
echo ========================================
echo.

REM Проверка переменной окружения ANDROID_HOME
if not defined ANDROID_HOME (
    echo ОШИБКА: ANDROID_HOME не установлен!
    echo Запустите setup-android-home.bat и перезапустите PowerShell.
    pause
    exit /b 1
)
echo Используется ANDROID_HOME=%ANDROID_HOME%
echo.

echo Проверка Maven...
call mvn --version
if %ERRORLEVEL% NEQ 0 (
    echo ОШИБКА: Maven не найден!
    pause
    exit /b 1
)

echo.
echo Проверка ADB...
call adb version
if %ERRORLEVEL% NEQ 0 (
    echo ОШИБКА: ADB не найден! Установите Android SDK.
    pause
    exit /b 1
)

echo.
echo Проверка подключенных устройств...
call adb devices
echo.

echo ВАЖНО: Убедитесь что:
echo 1. Appium Server запущен (в отдельном окне выполните: appium)
echo 2. Эмулятор Android запущен и виден в списке устройств выше
echo 3. Приложение Wikipedia установлено на устройстве
echo.
pause

echo.
echo Запуск тестов...
call mvn clean test "-Dsurefire.suiteXmlFiles=src/test/resources/testng-mobile.xml"

echo.
echo ========================================
echo Тесты завершены!
echo Отчеты доступны в: target\surefire-reports\index.html
echo ========================================
pause

