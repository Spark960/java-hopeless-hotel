package com.hotel.model;

import com.hotel.util.Identifiable;

/**
 * Customer class demonstrating Week 1 OOP concepts:
 * - Inheritance using 'extends' keyword
 * - Method overriding
 * - 'super' keyword usage
 */
public class Customer extends Person implements Identifiable {
    // Additional specific fields for Customer
    private String email;
    private String address;
    private Integer loyaltyPoints;
    
    // Constructor demonstrating 'super' keyword
    public Customer(String name, String contactNumber, String id, String email, String address) {
        super(name, contactNumber, id); // Call to superclass constructor
        this.email = email;
        this.address = address;
        this.loyaltyPoints = 0; // Autoboxing: int to Integer
    }
    
    // Overriding abstract method from Person class
    @Override
    public String getRole() {
        return "Customer";
    }
    
    // Method overloading demonstration
    public void addLoyaltyPoints(int points) {
        this.loyaltyPoints += points;
    }
    
    public void addLoyaltyPoints(Integer points) {
        // Unboxing: Integer to int
        this.loyaltyPoints += points.intValue();
    }
    
    // Additional getter and setter methods
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public Integer getLoyaltyPoints() {
        return loyaltyPoints;
    }
    
    public void setLoyaltyPoints(Integer loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
    }
    
    // Implementation of Identifiable interface
    @Override
    public String getId() {
        return super.getId();
    }
    
    @Override
    public void setId(String id) {
        // Note: In a real application, you might want to update the ID
        // For this demo, we'll keep the original ID from Person class
        // This demonstrates the interface implementation
    }
    
    // Method overriding with 'super' usage
    @Override
    public String toString() {
        return super.toString() + ", Email: " + email + ", Loyalty Points: " + loyaltyPoints;
    }
    
    @Override
    public String getFullDetails() {
        return super.getFullDetails() + " [Email: " + email + ", Points: " + loyaltyPoints + "]";
    }
    
    // Business logic method
    public boolean isPremiumCustomer() {
        // Autoboxing and comparison
        return loyaltyPoints >= 1000;
    }
}
