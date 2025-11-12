@echo off
echo ============================================
echo    BUILDING STUDENT MANAGEMENT SYSTEM
echo ============================================

echo Cleaning previous builds...
if exist *.class del *.class

echo Compiling Java files...
javac -cp ".;gson-2.8.8.jar" com/mycompany/project_quanlysinhvien/*.java

if %errorlevel% neq 0 (
    echo ❌ Compilation failed!
    pause
    exit /b 1
)

echo ✅ Compilation successful!

echo.
echo ============================================
echo    RUNNING STUDENT MANAGEMENT SYSTEM
echo ============================================

java -cp ".;gson-2.8.8.jar" com.mycompany.project_quanlysinhvien.MainGUI

pause