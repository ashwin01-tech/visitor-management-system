@echo off
setlocal enabledelayedexpansion
title Visitor Management System

:: ============================================================
::  VISITOR MANAGEMENT SYSTEM - Launcher
::  Starts the Java backend + Vite web frontend together.
::  Press Ctrl+C  (or close this window) to stop everything.
:: ============================================================

set "ROOT=%~dp0"
set "JAR=%ROOT%target\visitor-management-system-1.0-SNAPSHOT.jar"
set "WEB=%ROOT%web"

echo.
echo  =========================================
echo   Visitor Management System
echo  =========================================
echo.

:: ---------- 1. Build the JAR if it is missing ----------
if not exist "%JAR%" (
    echo [BUILD] JAR not found. Building with Maven...
    echo.
    cd /d "%ROOT%"
    call mvn package -q -DskipTests
    if errorlevel 1 (
        echo [ERROR] Maven build failed. Aborting.
        pause
        exit /b 1
    )
    echo [BUILD] Build successful.
    echo.
)

:: ---------- 2. Start Java backend in a new window ----------
echo [START] Launching Java backend...
start "VMS - Java Backend" /min java -jar "%JAR%"

:: ---------- 3. Install web deps if node_modules is missing ----------
if not exist "%WEB%\node_modules" (
    echo [NPM]   node_modules not found. Running npm install...
    cd /d "%WEB%"
    call npm install
    if errorlevel 1 (
        echo [ERROR] npm install failed. Aborting.
        goto :cleanup
    )
)

:: ---------- 4. Start Vite dev server in a new window ----------
echo [START] Launching Vite web frontend...
start "VMS - Vite Frontend" /min cmd /c "cd /d "%WEB%" && npm run dev"

echo.
echo  Both services are running.
echo  ----------------------------------------
echo   Java backend  ^>  minimised console
echo   Web frontend  ^>  minimised console
echo  ----------------------------------------
echo.
echo  Press any key to STOP everything and exit.
pause >nul

:cleanup
echo.
echo [STOP] Shutting down all VMS processes...

:: Kill the Java backend by matching the JAR name
for /f "tokens=2" %%p in ('wmic process where "commandline like '%%visitor-management-system%%'" get processid /format:list 2^>nul ^| findstr ProcessId') do (
    echo [STOP] Killing Java process PID %%p
    taskkill /PID %%p /F >nul 2>&1
)

:: Kill Vite (node process running in the VMS web dir)
for /f "tokens=2" %%p in ('wmic process where "commandline like '%%vite%%'" get processid /format:list 2^>nul ^| findstr ProcessId') do (
    echo [STOP] Killing Vite process PID %%p
    taskkill /PID %%p /F >nul 2>&1
)

echo [STOP] Done. Goodbye!
timeout /t 2 >nul
exit /b 0

