@echo off
setlocal
cd /d "%~dp0"
if not exist db mkdir db

start "CFP - Banco de Dados" java -cp "%~dp0lib\hsqldb.jar" org.hsqldb.Server -props "%~dp0server.properties"
timeout /t 3 /nobreak >nul

java -cp "%~dp0lib\hsqldb.jar;%~dp0out\production\Controle-Financeiro-Pessoal" br.com.cfp.views.TelaPrincipal
endlocal
