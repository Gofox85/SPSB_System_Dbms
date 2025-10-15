@echo off
echo Starting Smart Parking Booking System...
echo.

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo Error: Java is not installed or not in PATH
    echo Please install Java 11 or higher
    pause
    exit /b 1
)

REM Compile the project
echo Compiling project...
javac -cp "lib/*" -d out src/main/java/com/parking/**/*.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!
echo.

REM Run the application
echo Starting application...
java -cp "out;lib/*" --module-path "lib" --add-modules javafx.controls,javafx.fxml com.parking.ui.ParkingBookingApp

pause
