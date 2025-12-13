@echo off
REM Скрипт для запуска веб-тестов на Windows

echo ======================================
echo  Запуск веб-тестов Wikipedia
echo ======================================
echo.

echo Проверка Maven...
call mvn --version
if %ERRORLEVEL% NEQ 0 (
    echo ОШИБКА: Maven не найден! Установите Maven и добавьте его в PATH.
    pause
    exit /b 1
)

echo.
echo Запуск тестов...
call mvn clean test "-Dsurefire.suiteXmlFiles=src/test/resources/testng-web.xml"

echo.
echo ======================================
echo Тесты завершены!
echo Отчеты доступны в: target\surefire-reports\index.html
echo ======================================
pause

