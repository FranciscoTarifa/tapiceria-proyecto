@echo off
REM ===========================================
REM Script para ejecutar Tapiceria
REM ===========================================

echo.
echo ===========================================
echo    EJECUTANDO TAPICERIA
echo ===========================================
echo.

REM ir a la carpeta del proyecto
cd /d "%~dp0"

REM ejecutar con Maven
call apache-maven-3.9.6\bin\mvn.cmd spring-boot:run

echo.
echo ===========================================
echo    Presiona cualquier tecla para salir...
echo ===========================================
pause >nul