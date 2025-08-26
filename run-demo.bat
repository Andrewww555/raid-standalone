@echo off
setlocal
set SRC=src\main\java
set OUT=out

if exist %OUT% rmdir /S /Q %OUT%
mkdir %OUT%

rem compile all java sources under src/main/java
for /r %SRC% %%f in (*.java) do (
    if not exist "%OUT%\org" (
        mkdir "%OUT%"
    )
)

javac -encoding UTF-8 -d %OUT% -sourcepath %SRC% %SRC%\org\example\homework\raid\**\*.java
if errorlevel 1 goto :end

echo Running Demo...
java -cp %OUT% org.example.homework.raid.Demo

:end
endlocal
pause


