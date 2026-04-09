package com.hotel.model;

import com.hotel.util.Identifiable;

import java.io.Serializable;

/**
 * Room class demonstrating:
 * - OOP concepts (encapsulation, constructors)
 * - Serialization interface
 * - Wrapper classes usage
 */
public class Room implements Serializable, Identifiable {
    private static final long serialVersionUID = 1L;
    
    // Encapsulated private fields with wrapper classes
    private Integer roomNumber;
    private RoomType roomType;
    private Double pricePerDay;
    private Boolean isAvailable;
    private String description;
    
    // Constructor demonstrating 'this' keyword
    public Room(Integer roomNumber, RoomType roomType, Double pricePerDay, String description) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerDay = pricePerDay != null ? pricePerDay : roomType.getBasePrice();
        this.isAvailable = true; // Autoboxing: boolean to Boolean
        this.description = description;
    }
    
    // Constructor overloading
    public Room(Integer roomNumber, RoomType roomType) {
        this(roomNumber, roomType, roomType.getBasePrice(), roomType.getDescription());
    }
    
    // Getter and setter methods demonstrating wrapper class usage
    public Integer getRoomNumber() {
        return roomNumber;
    }
    
    public void setRoomNumber(Integer roomNumber) {
        this.roomNumber = roomNumber;
    }
    
    public RoomType getRoomType() {
        return roomType;
    }
    
    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }
    
    public Double getPricePerDay() {
        return pricePerDay;
    }
    
    public void setPricePerDay(Double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }
    
    public Boolean getIsAvailable() {
        return isAvailable;
    }
    
    public void setIsAvailable(Boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    // Business logic methods
    public boolean bookRoom() {
        if (isAvailable) {
            isAvailable = false; // Unboxing: Boolean to boolean
            return true;
        }
        return false;
    }
    
    public void checkoutRoom() {
        isAvailable = true; // Autoboxing: boolean to Boolean
    }
    
    // Method demonstrating wrapper class operations
    public double calculateTotalCost(int days) {
        // Using Double wrapper class
        Double totalCost = pricePerDay * days;
        return totalCost.doubleValue();
    }
    
    // Method overriding
    @Override
    public String toString() {
        return String.format("Room %d [%s] - $%.2f/day - %s", 
                roomNumber, roomType.getDisplayName(), pricePerDay, 
                isAvailable ? "Available" : "Occupied");
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Room room = (Room) obj;
        return roomNumber.equals(room.roomNumber);
    }
    
    @Override
    public int hashCode() {
        return roomNumber.hashCode();
    }
    
    // Implementation of Identifiable interface
    @Override
    public String getId() {
        return roomNumber.toString();
    }
    
    @Override
    public void setId(String id) {
        try {
            this.roomNumber = Integer.parseInt(id);
        } catch (NumberFormatException e) {
            // Handle invalid ID format
            System.err.println("Invalid room ID format: " + id);
        }
    }
}
