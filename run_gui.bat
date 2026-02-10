@echo off
cd /d "%~dp0"
set "JAVA_TOOL_OPTIONS="
echo Iniciando BioSystem Laboratory...
echo.
echo Autenticacion automatica:
echo Usuario: patmic
echo Contrasena: 123
echo.

(
  echo patmic
  echo 123
) | "C:\Program Files\apache-maven-3.9.10\bin\mvn.cmd" -Djava.awt.headless=false javafx:run

pause
