@echo off
echo Testing JavaFX Charts...
echo.

echo Compiling charts test...
call mvn clean compile

if %errorlevel% neq 0 (
    echo Build failed!
    pause
    exit /b 1
)

echo Running charts test...
call mvn exec:java -Dexec.mainClass="com.studentregistration.TestCharts"

pause
