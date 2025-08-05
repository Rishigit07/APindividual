@echo off
echo Starting Student Course Registration System...
echo.

REM Check if Maven is installed
mvn --version >nul 2>&1
if %errorlevel% neq 0 (
    echo Maven is not installed or not in PATH
    echo Please install Maven first
    pause
    exit /b 1
)

echo Cleaning and compiling project...
call mvn clean compile

if %errorlevel% neq 0 (
    echo Build failed!
    pause
    exit /b 1
)

echo Running application...
call mvn javafx:run

pause
