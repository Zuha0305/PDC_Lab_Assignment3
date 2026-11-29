
@echo off
set "MPJ_HOME=C:\MPJ"

echo Stopping MPJ Express Daemon...
call "%MPJ_HOME%\bin\mpjdaemon.bat" -halt

pause
