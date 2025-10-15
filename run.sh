#!/bin/bash

echo "Starting Smart Parking Booking System..."
echo

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "Error: Java is not installed or not in PATH"
    echo "Please install Java 11 or higher"
    exit 1
fi

# Compile the project
echo "Compiling project..."
javac -cp "lib/*" -d out src/main/java/com/parking/**/*.java

if [ $? -ne 0 ]; then
    echo "Compilation failed!"
    exit 1
fi

echo "Compilation successful!"
echo

# Run the application
echo "Starting application..."
java -cp "out:lib/*" --module-path "lib" --add-modules javafx.controls,javafx.fxml com.parking.ui.ParkingBookingApp
