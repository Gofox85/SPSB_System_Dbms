package com.parking.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // Oracle Database Configuration
    private static final String URL = "jdbc:oracle:thin:@localhost:1521:XE"; // For Oracle XE
    // Alternative URLs:
    // private static final String URL = "jdbc:oracle:thin:@localhost:1521:ORCL"; // For Oracle Standard
    // private static final String URL = "jdbc:oracle:thin:@//localhost:1521/XEPDB1"; // For Oracle XE PDB
    
    private static final String USERNAME = "system"; // Your Oracle username
    private static final String PASSWORD = "sanjay"; // Your Oracle password
    
    private static Connection connection = null;
    
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("oracle.jdbc.driver.OracleDriver");
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                System.out.println("Oracle Database connected successfully!");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("Oracle JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Oracle Database connection failed!");
            e.printStackTrace();
        }
        return connection;
    }
    
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Oracle Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing Oracle database connection!");
            e.printStackTrace();
        }
    }
}
