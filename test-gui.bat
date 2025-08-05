@echo off
echo Testing JavaFX GUI...
echo.

echo Compiling test GUI...
call mvn clean compile

if %errorlevel% neq 0 (
    echo Build failed!
    pause
    exit /b 1
)

echo Running test GUI...
call mvn exec:java -Dexec.mainClass="com.studentregistration.TestGUI"

pause
