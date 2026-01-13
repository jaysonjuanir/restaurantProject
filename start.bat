@echo off
cd /d "%~dp0"

start "reservation" cmd /c "cd /d "%~dp0reservation" && runReservation.bat"
start "notification" cmd /c "cd /d "%~dp0notification" && runNotification.bat"