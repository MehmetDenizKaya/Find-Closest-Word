@echo off
echo Compiling Trie project...
javac *.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b %errorlevel%
)
echo.
echo Running Spell Checker...
echo (Make sure dictionary.txt is in this folder)
echo ------------------------------------------
java Main
echo ------------------------------------------
echo.
pause
