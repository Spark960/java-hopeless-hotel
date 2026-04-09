package com.hotel.model;

import com.hotel.util.Identifiable;

import java.time.LocalDate;
import java.io.Serializable;

/**
 * Booking class demonstrating:
 * - OOP concepts (composition, encapsulation)
 * - Serialization interface
 * - Wrapper classes and LocalDate usage
 */
public class Booking implements Serializable, Identifiable {
    private static final long serialVersionUID = 1L;
    
    // Encapsulated private fields
    private String bookingId;
    private Customer customer;
    private Room room;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Integer numberOfDays;
    private Double totalAmount;
    private Boolean isActive;
    private LocalDate bookingDate;
    
    // Constructor demonstrating composition
    public Booking(String bookingId, Customer customer, Room room, 
                   LocalDate checkInDate, LocalDate checkOutDate) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.numberOfDays = calculateDays(); // Autoboxing: int to Integer
        this.totalAmount = calculateTotalAmount(); // Autoboxing: double to Double
        this.isActive = true; // Autoboxing: boolean to Boolean
        this.bookingDate = LocalDate.now();
    }
    
    // Private helper method
    private Integer calculateDays() {
        return (int) java.time.temporal.ChronoUnit.DAYS.between(checkInDate, checkOutDate);
    }
    
    // Private helper method demonstrating wrapper class usage
    private Double calculateTotalAmount() {
        // Using Double wrapper class for calculation
        Double baseAmount = room.getPricePerDay() * numberOfDays;
        // Apply 10% tax
        Double taxAmount = baseAmount * 0.1;
        return baseAmount + taxAmount;
    }
    
    // Getter and setter methods
    public String getBookingId() {
        return bookingId;
    }
    
    public Customer getCustomer() {
        return customer;
    }
    
    public Room getRoom() {
        return room;
    }
    
    public LocalDate getCheckInDate() {
        return checkInDate;
    }
    
    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }
    
    public Integer getNumberOfDays() {
        return numberOfDays;
    }
    
    public Double getTotalAmount() {
        return totalAmount;
    }
    
    public Boolean getIsActive() {
        return isActive;
    }
    
    public LocalDate getBookingDate() {
        return bookingDate;
    }
    
    // Business logic methods
    public void cancelBooking() {
        this.isActive = false; // Unboxing: Boolean to boolean
        room.checkoutRoom(); // Make room available again
    }
    
    public boolean isValidBooking() {
        // Demonstrate wrapper class comparison
        return isActive && numberOfDays > 0 && totalAmount > 0;
    }
    
    // Method demonstrating polymorphism through customer interaction
    public String getBookingDetails() {
        return String.format("Booking ID: %s\nCustomer: %s\nRoom: %s\nCheck-in: %s\nCheck-out: %s\nDays: %d\nTotal: $%.2f\nStatus: %s",
                bookingId, customer.getName(), room.toString(), 
                checkInDate, checkOutDate, numberOfDays, totalAmount,
                isActive ? "Active" : "Cancelled");
    }
    
    // Method demonstrating wrapper class operations
    public void applyDiscount(Double discountPercentage) {
        if (discountPercentage > 0 && discountPercentage <= 100) {
            Double discountAmount = totalAmount * (discountPercentage / 100);
            totalAmount = totalAmount - discountAmount;
        }
    }
    
    @Override
    public String toString() {
        return String.format("Booking %s: %s - Room %d ($%.2f)", 
                bookingId, customer.getName(), room.getRoomNumber(), totalAmount);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Booking booking = (Booking) obj;
        return bookingId.equals(booking.bookingId);
    }
    
    @Override
    public int hashCode() {
        return bookingId.hashCode();
    }
    
    // Implementation of Identifiable interface
    @Override
    public String getId() {
        return bookingId;
    }
    
    @Override
    public void setId(String id) {
        this.bookingId = id;
    }
}
