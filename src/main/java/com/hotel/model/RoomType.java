package com.hotel.model;

/**
 * Enumeration for Room Types demonstrating Week 2 concepts:
 * - Enum with constructors and methods
 * - Custom properties and behaviors
 */
public enum RoomType {
    SINGLE("Single Room", 100.0, 1, "Basic single occupancy room"),
    DOUBLE("Double Room", 150.0, 2, "Standard double occupancy room"),
    DELUXE("Deluxe Room", 250.0, 2, "Premium room with additional amenities"),
    SUITE("Suite", 400.0, 4, "Luxury suite with multiple rooms");
    
    private final String displayName;
    private final Double basePrice;
    private final Integer maxOccupancy;
    private final String description;
    
    // Enum constructor
    RoomType(String displayName, Double basePrice, Integer maxOccupancy, String description) {
        this.displayName = displayName;
        this.basePrice = basePrice;
        this.maxOccupancy = maxOccupancy;
        this.description = description;
    }
    
    // Enum methods demonstrating autoboxing/unboxing
    public String getDisplayName() {
        return displayName;
    }
    
    public Double getBasePrice() {
        return basePrice;
    }
    
    public Integer getMaxOccupancy() {
        return maxOccupancy;
    }
    
    public String getDescription() {
        return description;
    }
    
    // Custom method demonstrating enum behavior
    public boolean isLuxury() {
        return this == DELUXE || this == SUITE;
    }
    
    // Method demonstrating wrapper class usage
    public double getPriceWithTax(double taxRate) {
        // Autoboxing: primitive double to Double
        Double taxAmount = basePrice * taxRate;
        // Unboxing: Double to primitive double
        return basePrice + taxAmount;
    }
    
    // Static method for enum lookup
    public static RoomType fromString(String text) {
        for (RoomType type : RoomType.values()) {
            if (type.displayName.equalsIgnoreCase(text) || 
                type.name().equalsIgnoreCase(text)) {
                return type;
            }
        }
        throw new IllegalArgumentException("No room type found for: " + text);
    }
    
    @Override
    public String toString() {
        return displayName + " - $" + basePrice + "/night";
    }
}
