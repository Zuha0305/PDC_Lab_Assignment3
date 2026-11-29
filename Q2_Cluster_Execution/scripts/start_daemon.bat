
@echo off
set "MPJ_HOME=C:\MPJ"

echo Checking MPJ Express Daemon Status...
call "%MPJ_HOME%\bin\mpjdaemon.bat" -status

pause
