@echo off
echo Checking application resources...
echo.

echo Compiling resource checker...
call mvn clean compile

if %errorlevel% neq 0 (
    echo Build failed!
    pause
    exit /b 1
)

echo Running resource check...
call mvn exec:java -Dexec.mainClass="com.studentregistration.util.ResourceChecker"

echo.
echo Running main application...
call mvn javafx:run

pause
