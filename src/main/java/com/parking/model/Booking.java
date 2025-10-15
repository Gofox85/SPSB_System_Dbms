package com.parking.model;

import java.time.LocalDateTime;

public class Booking {
    private int bookingId;
    private int userId;
    private int slotId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private double totalAmount;
    private String status; // "Active", "Completed", "Cancelled"
    private LocalDateTime bookingDate;
    
    public Booking() {}
    
    public Booking(int userId, int slotId, LocalDateTime startTime, LocalDateTime endTime, double totalAmount) {
        this.userId = userId;
        this.slotId = slotId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.totalAmount = totalAmount;
        this.status = "Active";
        this.bookingDate = LocalDateTime.now();
    }
    
    // Getters and Setters
    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }
    
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    
    public int getSlotId() { return slotId; }
    public void setSlotId(int slotId) { this.slotId = slotId; }
    
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    
    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
    
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public LocalDateTime getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDateTime bookingDate) { this.bookingDate = bookingDate; }
}
