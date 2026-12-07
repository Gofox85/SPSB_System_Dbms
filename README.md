# Smart Parking Slot Booking System

A simple Java-based parking slot booking system with JavaFX frontend and Oracle JDBC database.

## Features

- **User Management**: Register/Login with username, email, phone, and vehicle number
- **Slot Management**: View available parking slots with real-time availability
- **Booking System**: Book parking slots with start/end time and automatic pricing
- **Booking History**: View and cancel active bookings
- **Real-time Updates**: Slot availability updates automatically when booked/cancelled

## Database Setup

1. Install MySQL Server
2. Create database using the provided SQL file:
   ```sql
   mysql -u root -p < database_schema.sql
   ```
3. Update database connection details in `DatabaseConnection.java`:
   - Change `USERNAME` and `PASSWORD` to your MySQL credentials

## Project Structure

```
src/main/java/com/parking/
├── model/
│   ├── User.java           # User entity
│   ├── ParkingSlot.java    # Parking slot entity
│   └── Booking.java        # Booking entity
├── database/
│   └── DatabaseConnection.java  # Database connection management
├── service/
│   ├── UserService.java         # User operations
│   ├── ParkingSlotService.java  # Slot operations
│   └── BookingService.java      # Booking operations
└── ui/
    └── ParkingBookingApp.java   # Main JavaFX application
```

## How to Run

1. **Prerequisites**:
   - Java 8 or higher
   - JavaFX SDK
   - MySQL Server
   - MySQL JDBC Driver

2. **Setup**:
   - Add MySQL JDBC driver to your classpath
   - Ensure JavaFX is properly configured
   - Update database credentials in `DatabaseConnection.java`

3. **Run the application**:
   ```bash
   javac -cp "path/to/mysql-connector.jar:path/to/javafx/lib/*" src/main/java/com/parking/**/*.java
   java -cp ".:path/to/mysql-connector.jar:path/to/javafx/lib/*" com.parking.ui.ParkingBookingApp
   ```

## Usage

1. **Login/Register**: Enter your details to login or create a new account
2. **View Slots**: Browse available parking slots with rates and locations
3. **Book Slot**: Click "Book" on any available slot and set your booking time
4. **Manage Bookings**: View your bookings and cancel active ones
5. **Logout**: Return to login screen

## Database Schema

- **users**: User information
- **parking_slots**: Available parking slots with rates
- **bookings**: User bookings with timing and status
- **payments**: Payment records (for future enhancement)

## Sample Data

The system comes with sample parking slots:
- Ground Floor slots (₹50/hour)
- Premium slots (₹60/hour) 
- Electric charging slots (₹80/hour)

## Future Enhancements

- Payment integration
- Admin panel for slot management
- Email notifications
- Mobile app integration
- Real-time slot monitoring
