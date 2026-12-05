@echo off
setlocal
cd /d "%~dp0"
if not exist db mkdir db
java -cp "%~dp0lib\hsqldb.jar" org.hsqldb.Server -props "%~dp0server.properties"
endlocal
