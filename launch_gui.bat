@echo off
title BioSystem Laboratory - GUI
cd /d "d:\Documentos\Mateo\BioSystem-Lab"
set "JAVA_TOOL_OPTIONS="

cls
echo ========================================
echo    BioSystem Laboratory
echo ========================================
echo.
echo Compilando e iniciando la aplicacion...
echo.

(
  echo patmic
  echo 123
) | "C:\Program Files\apache-maven-3.9.10\bin\mvn.cmd" -Djava.awt.headless=false javafx:run

pause
