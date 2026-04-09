package com.hotel.model;

import java.io.Serializable;

/**
 * Abstract base class demonstrating Week 1 OOP concepts:
 * - Abstraction using abstract class
 * - Encapsulation with private fields and public methods
 * - Polymorphism through abstract methods
 */
public abstract class Person implements Serializable {
    // Encapsulated private fields
    private static final long serialVersionUID = 1L;
    private String name;
    private String contactNumber;
    private final String id;
    
    // Constructor demonstrating 'this' keyword usage
    public Person(String name, String contactNumber, String id) {
        this.name = name;
        this.contactNumber = contactNumber;
        this.id = id;
    }
    
    // Abstract method demonstrating polymorphism
    public abstract String getRole();
    
    // Concrete methods
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getContactNumber() {
        return contactNumber;
    }
    
    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
    
    public String getId() {
        return id;
    }
    
    // Method overriding demonstration
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Contact: " + contactNumber;
    }
    
    // Method demonstrating polymorphism
    public String getFullDetails() {
        return getRole() + " - " + toString();
    }
}
