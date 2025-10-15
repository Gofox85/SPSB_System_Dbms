package com.parking.model;

import java.time.LocalDateTime;

public class ParkingSlot {
    private int slotId;
    private String slotNumber;
    private String location;
    private boolean isAvailable;
    private double hourlyRate;
    private String slotType; // "Standard", "Premium", "Electric"
    
    public ParkingSlot() {}
    
    public ParkingSlot(String slotNumber, String location, double hourlyRate, String slotType) {
        this.slotNumber = slotNumber;
        this.location = location;
        this.isAvailable = true;
        this.hourlyRate = hourlyRate;
        this.slotType = slotType;
    }
    
    // Getters and Setters
    public int getSlotId() { return slotId; }
    public void setSlotId(int slotId) { this.slotId = slotId; }
    
    public String getSlotNumber() { return slotNumber; }
    public void setSlotNumber(String slotNumber) { this.slotNumber = slotNumber; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
    
    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }
    
    public String getSlotType() { return slotType; }
    public void setSlotType(String slotType) { this.slotType = slotType; }
}
