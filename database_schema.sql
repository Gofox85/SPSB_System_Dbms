-- Smart Parking Slot Booking System Database Schema
-- Create database
CREATE DATABASE IF NOT EXISTS parking_system;
USE parking_system;

-- Users table
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone_number VARCHAR(15) NOT NULL,
    vehicle_number VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Parking slots table
CREATE TABLE parking_slots (
    slot_id INT PRIMARY KEY AUTO_INCREMENT,
    slot_number VARCHAR(10) NOT NULL UNIQUE,
    location VARCHAR(100) NOT NULL,
    is_available BOOLEAN DEFAULT TRUE,
    hourly_rate DECIMAL(10,2) NOT NULL,
    slot_type ENUM('Standard', 'Premium', 'Electric') DEFAULT 'Standard',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Bookings table
CREATE TABLE bookings (
    booking_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    slot_id INT NOT NULL,
    start_time DATETIME NOT NULL,
    end_time DATETIME NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    status ENUM('Active', 'Completed', 'Cancelled') DEFAULT 'Active',
    booking_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (slot_id) REFERENCES parking_slots(slot_id) ON DELETE CASCADE
);

-- Payments table
CREATE TABLE payments (
    payment_id INT PRIMARY KEY AUTO_INCREMENT,
    booking_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_method ENUM('Cash', 'Card', 'UPI', 'Wallet') NOT NULL,
    payment_status ENUM('Pending', 'Completed', 'Failed') DEFAULT 'Pending',
    payment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (booking_id) REFERENCES bookings(booking_id) ON DELETE CASCADE
);

-- Insert sample data
INSERT INTO parking_slots (slot_number, location, hourly_rate, slot_type) VALUES
('A001', 'Ground Floor - Near Entrance', 50.00, 'Standard'),
('A002', 'Ground Floor - Near Entrance', 50.00, 'Standard'),
('A003', 'Ground Floor - Near Elevator', 60.00, 'Premium'),
('B001', 'First Floor - Near Stairs', 45.00, 'Standard'),
('B002', 'First Floor - Near Stairs', 45.00, 'Standard'),
('C001', 'Basement - Electric Charging', 80.00, 'Electric'),
('C002', 'Basement - Electric Charging', 80.00, 'Electric');

-- Insert sample user
INSERT INTO users (username, email, phone_number, vehicle_number) VALUES
('john_doe', 'john@email.com', '9876543210', 'KA01AB1234'),
('jane_smith', 'jane@email.com', '9876543211', 'KA02CD5678');
