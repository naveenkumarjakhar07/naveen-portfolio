@echo off
cd src
echo Compiling Smart Lost & Found System...
javac --module-path "C:\javafx-sdk-25.0.2\lib" --add-modules javafx.controls app\MainApp.java view\Dashboard.java model\*.java controller\*.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b
)
echo Running...
java --module-path "C:\javafx-sdk-25.0.2\lib" --add-modules javafx.controls app.MainApp
pause