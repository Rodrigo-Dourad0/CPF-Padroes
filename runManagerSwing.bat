@echo off
setlocal
cd /d "%~dp0"
java -cp "%~dp0lib\hsqldb.jar" org.hsqldb.util.DatabaseManagerSwing
endlocal
