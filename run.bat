@echo off
setlocal
cd /d "%~dp0"

if defined JAVA_HOME (
    set "JAVA_CMD=%JAVA_HOME%\bin\java.exe"
    set "JAVAC_CMD=%JAVA_HOME%\bin\javac.exe"
) else (
    set "JAVA_CMD=java"
    set "JAVAC_CMD=javac"
)

if not exist build mkdir build

set CP=lib\jcalendar-1.4\lib\jcalendar-1.4.jar;lib\jcalendar-1.4\lib\jgoodies-common-1.2.0.jar;lib\jcalendar-1.4\lib\jgoodies-looks-2.4.1.jar;lib\mysql-connector-j-9.6.0\mysql-connector-j-9.6.0.jar;lib\rs2xml.jar

"%JAVAC_CMD%" -encoding UTF-8 --release 25 -cp "%CP%" -d build src\employee\management\system\*.java
if errorlevel 1 (
    echo Java compilation failed.
    exit /b 1
)

"%JAVA_CMD%" -cp "build;src;%CP%" employee.management.system.Splash
