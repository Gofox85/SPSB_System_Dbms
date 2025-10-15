-- Smart Parking Slot Booking System - Oracle Database Schema
-- Create user and grant privileges
CREATE USER PARKING_USER IDENTIFIED BY password123;
GRANT CONNECT, RESOURCE TO PARKING_USER;
GRANT CREATE SESSION TO PARKING_USER;
GRANT CREATE TABLE TO PARKING_USER;
GRANT CREATE SEQUENCE TO PARKING_USER;

-- Connect as PARKING_USER
CONNECT PARKING_USER/password123;

-- Create sequences for auto-incrementing IDs
CREATE SEQUENCE users_seq START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE parking_slots_seq START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE bookings_seq START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE payments_seq START WITH 1 INCREMENT BY 1;

-- Users table
CREATE TABLE users (
    user_id NUMBER PRIMARY KEY,
    username VARCHAR2(50) NOT NULL UNIQUE,
    email VARCHAR2(100) NOT NULL UNIQUE,
    phone_number VARCHAR2(15) NOT NULL,
    vehicle_number VARCHAR2(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Parking slots table
CREATE TABLE parking_slots (
    slot_id NUMBER PRIMARY KEY,
    slot_number VARCHAR2(10) NOT NULL UNIQUE,
    location VARCHAR2(100) NOT NULL,
    is_available NUMBER(1) DEFAULT 1 CHECK (is_available IN (0,1)),
    hourly_rate NUMBER(10,2) NOT NULL,
    slot_type VARCHAR2(20) DEFAULT 'Standard' CHECK (slot_type IN ('Standard', 'Premium', 'Electric')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Bookings table
CREATE TABLE bookings (
    booking_id NUMBER PRIMARY KEY,
    user_id NUMBER NOT NULL,
    slot_id NUMBER NOT NULL,
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP NOT NULL,
    total_amount NUMBER(10,2) NOT NULL,
    status VARCHAR2(20) DEFAULT 'Active' CHECK (status IN ('Active', 'Completed', 'Cancelled')),
    booking_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_booking_user FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    CONSTRAINT fk_booking_slot FOREIGN KEY (slot_id) REFERENCES parking_slots(slot_id) ON DELETE CASCADE
);

-- Payments table
CREATE TABLE payments (
    payment_id NUMBER PRIMARY KEY,
    booking_id NUMBER NOT NULL,
    amount NUMBER(10,2) NOT NULL,
    payment_method VARCHAR2(20) NOT NULL CHECK (payment_method IN ('Cash', 'Card', 'UPI', 'Wallet')),
    payment_status VARCHAR2(20) DEFAULT 'Pending' CHECK (payment_status IN ('Pending', 'Completed', 'Failed')),
    payment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_payment_booking FOREIGN KEY (booking_id) REFERENCES bookings(booking_id) ON DELETE CASCADE
);

-- Create triggers for auto-incrementing IDs
CREATE OR REPLACE TRIGGER users_trigger
    BEFORE INSERT ON users
    FOR EACH ROW
BEGIN
    IF :NEW.user_id IS NULL THEN
        :NEW.user_id := users_seq.NEXTVAL;
    END IF;
END;
/

CREATE OR REPLACE TRIGGER parking_slots_trigger
    BEFORE INSERT ON parking_slots
    FOR EACH ROW
BEGIN
    IF :NEW.slot_id IS NULL THEN
        :NEW.slot_id := parking_slots_seq.NEXTVAL;
    END IF;
END;
/

CREATE OR REPLACE TRIGGER bookings_trigger
    BEFORE INSERT ON bookings
    FOR EACH ROW
BEGIN
    IF :NEW.booking_id IS NULL THEN
        :NEW.booking_id := bookings_seq.NEXTVAL;
    END IF;
END;
/

CREATE OR REPLACE TRIGGER payments_trigger
    BEFORE INSERT ON payments
    FOR EACH ROW
BEGIN
    IF :NEW.payment_id IS NULL THEN
        :NEW.payment_id := payments_seq.NEXTVAL;
    END IF;
END;
/

-- Insert sample parking slots data
INSERT INTO parking_slots (slot_number, location, hourly_rate, slot_type) VALUES
('A001', 'Ground Floor - Near Entrance', 50.00, 'Standard');
INSERT INTO parking_slots (slot_number, location, hourly_rate, slot_type) VALUES
('A002', 'Ground Floor - Near Entrance', 50.00, 'Standard');
INSERT INTO parking_slots (slot_number, location, hourly_rate, slot_type) VALUES
('A003', 'Ground Floor - Near Elevator', 60.00, 'Premium');
INSERT INTO parking_slots (slot_number, location, hourly_rate, slot_type) VALUES
('B001', 'First Floor - Near Stairs', 45.00, 'Standard');
INSERT INTO parking_slots (slot_number, location, hourly_rate, slot_type) VALUES
('B002', 'First Floor - Near Stairs', 45.00, 'Standard');
INSERT INTO parking_slots (slot_number, location, hourly_rate, slot_type) VALUES
('C001', 'Basement - Electric Charging', 80.00, 'Electric');
INSERT INTO parking_slots (slot_number, location, hourly_rate, slot_type) VALUES
('C002', 'Basement - Electric Charging', 80.00, 'Electric');

-- Insert sample users data
INSERT INTO users (username, email, phone_number, vehicle_number) VALUES
('john_doe', 'john@email.com', '9876543210', 'KA01AB1234');
INSERT INTO users (username, email, phone_number, vehicle_number) VALUES
('jane_smith', 'jane@email.com', '9876543211', 'KA02CD5678');

-- Commit the transaction
COMMIT;

-- Display success message
SELECT 'Oracle Database setup completed successfully!' AS STATUS FROM DUAL;
