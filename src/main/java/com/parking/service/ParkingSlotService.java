package com.parking.service;

import com.parking.database.DatabaseConnection;
import com.parking.model.ParkingSlot;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ParkingSlotService {
    
    public List<ParkingSlot> getAllAvailableSlots() {
        List<ParkingSlot> slots = new ArrayList<>();
        String query = "SELECT * FROM parking_slots WHERE is_available = true";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                ParkingSlot slot = new ParkingSlot();
                slot.setSlotId(rs.getInt("slot_id"));
                slot.setSlotNumber(rs.getString("slot_number"));
                slot.setLocation(rs.getString("location"));
                slot.setAvailable(rs.getBoolean("is_available"));
                slot.setHourlyRate(rs.getDouble("hourly_rate"));
                slot.setSlotType(rs.getString("slot_type"));
                slots.add(slot);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching available slots: " + e.getMessage());
        }
        return slots;
    }
    
    public ParkingSlot getSlotById(int slotId) {
        String query = "SELECT * FROM parking_slots WHERE slot_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, slotId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                ParkingSlot slot = new ParkingSlot();
                slot.setSlotId(rs.getInt("slot_id"));
                slot.setSlotNumber(rs.getString("slot_number"));
                slot.setLocation(rs.getString("location"));
                slot.setAvailable(rs.getBoolean("is_available"));
                slot.setHourlyRate(rs.getDouble("hourly_rate"));
                slot.setSlotType(rs.getString("slot_type"));
                return slot;
            }
        } catch (SQLException e) {
            System.err.println("Error fetching slot: " + e.getMessage());
        }
        return null;
    }
    
    public boolean updateSlotAvailability(int slotId, boolean isAvailable) {
        String query = "UPDATE parking_slots SET is_available = ? WHERE slot_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setBoolean(1, isAvailable);
            stmt.setInt(2, slotId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error updating slot availability: " + e.getMessage());
            return false;
        }
    }
}
