@echo off
cd /d "%~dp0"
set PORT=%SERVER_PORT%
if "%PORT%"=="" set PORT=9124

if /i "%~1"=="h2" (
    echo Starting Municipality System with embedded H2 database on http://localhost:%PORT% ...
    call mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=h2
) else (
    echo Starting Municipality System on http://localhost:%PORT% ...
    call mvnw.cmd spring-boot:run %*
)
pause
