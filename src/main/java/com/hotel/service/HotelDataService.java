package com.hotel.service;

import com.hotel.model.*;
import com.hotel.util.FileIOManager;
import java.io.*;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Hotel data service demonstrating Week 8 concepts:
 * - Collection interfaces (List, Set, Map)
 * - List interface and ArrayList implementation
 * - Iterator usage
 * - Collection operations and algorithms
 */
public class HotelDataService {
    // Collection framework usage - List interface with ArrayList
    private final List<Room> rooms;
    private final List<Customer> customers;
    private final List<Booking> bookings;
    
    // Revenue tracking for completed bookings
    private final List<Booking> completedBookings;
    
    // Additional collections for demonstration
    private final Set<String> uniqueRoomNumbers;
    private final Map<String, Customer> customerMap;
    private final Map<Integer, Room> roomMap;
    
    // File paths for data persistence
    private static final String ROOMS_FILE = "data/rooms.ser";
    private static final String CUSTOMERS_FILE = "data/customers.ser";
    private static final String BOOKINGS_FILE = "data/bookings.ser";
    
    public HotelDataService() {
        // Initialize collections - demonstrating ArrayList usage
        this.rooms = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.bookings = new ArrayList<>();
        this.completedBookings = new ArrayList<>();
        
        // Initialize other collections
        this.uniqueRoomNumbers = new HashSet<>();
        this.customerMap = new HashMap<>();
        this.roomMap = new HashMap<>();
        
        // Load data from files
        loadData();
    }
    
    // Room management methods demonstrating List operations
    public boolean addRoom(Room room) {
        if (room != null && !roomMap.containsKey(room.getRoomNumber())) {
            rooms.add(room); // ArrayList add operation
            roomMap.put(room.getRoomNumber(), room); // Map put operation
            uniqueRoomNumbers.add(room.getRoomNumber().toString()); // Set add operation
            // Auto-save to persist data
            saveData();
            return true;
        }
        return false;
    }
    
    public boolean removeRoom(Integer roomNumber) {
        // Demonstrate removeIf method with lambda
        boolean removed = rooms.removeIf(room -> room.getRoomNumber().equals(roomNumber));
        if (removed) {
            roomMap.remove(roomNumber);
            uniqueRoomNumbers.remove(roomNumber.toString());
        }
        return removed;
    }
    
    public Room findRoom(Integer roomNumber) {
        return roomMap.get(roomNumber); // Map get operation
    }
    
    public List<Room> getAllRooms() {
        return new ArrayList<>(rooms); // Return copy to prevent external modification
    }
    
    public List<Room> getAvailableRooms() {
        // Demonstrate stream API and filtering
        return rooms.stream()
                .filter(Room::getIsAvailable)
                .collect(Collectors.toList());
    }
    
    public List<Room> getRoomsByType(RoomType roomType) {
        // Demonstrate filtering with predicate
        return rooms.stream()
                .filter(room -> room.getRoomType().equals(roomType))
                .collect(Collectors.toList());
    }
    
    // Customer management methods
    public boolean addCustomer(Customer customer) {
        if (customer != null && !customerMap.containsKey(customer.getId())) {
            customers.add(customer);
            customerMap.put(customer.getId(), customer);
            // Auto-save to persist data
            saveData();
            return true;
        }
        return false;
    }
    
    public Customer findCustomer(String customerId) {
        return customerMap.get(customerId);
    }
    
    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers);
    }
    
    public List<Customer> searchCustomersByName(String name) {
        // Demonstrate case-insensitive search
        return customers.stream()
                .filter(customer -> customer.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    // Booking management methods
    public boolean addBooking(Booking booking) {
        if (booking != null && !bookings.contains(booking)) {
            bookings.add(booking);
            // Auto-save to persist data
            saveData();
            return true;
        }
        return false;
    }
    
    public boolean cancelBooking(String bookingId) {
        // Demonstrate iterator usage
        Iterator<Booking> iterator = bookings.iterator();
        while (iterator.hasNext()) {
            Booking booking = iterator.next();
            if (booking.getBookingId().equals(bookingId)) {
                booking.cancelBooking();
                iterator.remove(); // Safe removal using iterator
                return true;
            }
        }
        return false;
    }
    
    public boolean checkoutBooking(String bookingId) {
        // Demonstrate iterator usage for checkout
        Iterator<Booking> iterator = bookings.iterator();
        while (iterator.hasNext()) {
            Booking booking = iterator.next();
            if (booking.getBookingId().equals(bookingId) && booking.getIsActive()) {
                // Debug: Check room availability before checkout
                Room room = booking.getRoom();
                Customer customer = booking.getCustomer();
                
                System.out.println("DEBUG: Checkout - Room " + room.getRoomNumber() + " availability before: " + room.getIsAvailable());
                System.out.println("DEBUG: Checkout - Customer " + customer.getName() + " will be removed from system");
                
                booking.cancelBooking(); // This will make room available again
                iterator.remove(); // Remove booking from active list
                
                // Add to completed bookings for revenue tracking
                completedBookings.add(booking);
                
                // Remove customer from customer list and maps
                customers.remove(customer);
                customerMap.remove(customer.getId());
                
                System.out.println("DEBUG: Checkout - Room " + room.getRoomNumber() + " availability after: " + room.getIsAvailable());
                System.out.println("DEBUG: Checkout - Customer " + customer.getName() + " removed from system");
                System.out.println("DEBUG: Checkout - Booking moved to completed list, revenue preserved: $" + booking.getTotalAmount());
                
                saveData(); // Persist changes
                return true;
            }
        }
        return false;
    }
    
    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings);
    }
    
    public List<Booking> getActiveBookings() {
        // Demonstrate filtering with predicate
        return bookings.stream()
                .filter(Booking::getIsActive)
                .collect(Collectors.toList());
    }
    
    public List<Booking> getCompletedBookings() {
        return new ArrayList<>(completedBookings);
    }
    
    public List<Booking> getBookingsByCustomer(String customerId) {
        return bookings.stream()
                .filter(booking -> booking.getCustomer().getId().equals(customerId))
                .collect(Collectors.toList());
    }
    
    // Collection utility methods demonstrating various operations
    public void sortRoomsByNumber() {
        // Demonstrate Collections.sort with comparator
        rooms.sort(Comparator.comparing(Room::getRoomNumber));
    }
    
    public void sortRoomsByPrice() {
        // Demonstrate sorting by price
        rooms.sort(Comparator.comparing(Room::getPricePerDay));
    }
    
    public void sortCustomersByName() {
        // Demonstrate sorting by name
        customers.sort(Comparator.comparing(Customer::getName));
    }
    
    public void sortBookingsByDate() {
        // Demonstrate sorting by date
        bookings.sort(Comparator.comparing(Booking::getBookingDate));
    }
    
    // Demonstrate Iterator usage
    public void printAllRoomDetails() {
        System.out.println("=== All Room Details ===");
        Iterator<Room> iterator = rooms.iterator();
        while (iterator.hasNext()) {
            Room room = iterator.next();
            System.out.println(room.toString());
        }
    }
    
    // Demonstrate ListIterator usage
    public void printRoomsWithListIterator() {
        System.out.println("=== Room Details (Forward) ===");
        ListIterator<Room> listIterator = rooms.listIterator();
        while (listIterator.hasNext()) {
            Room room = listIterator.next();
            System.out.println("Index " + listIterator.previousIndex() + ": " + room);
        }
        
        System.out.println("=== Room Details (Backward) ===");
        while (listIterator.hasPrevious()) {
            Room room = listIterator.previous();
            System.out.println("Index " + listIterator.nextIndex() + ": " + room);
        }
    }
    
    // Demonstrate collection operations
    public int getRoomCount() {
        return rooms.size(); // ArrayList size method
    }
    
    public int getCustomerCount() {
        return customers.size();
    }
    
    public int getBookingCount() {
        return bookings.size();
    }
    
    public boolean hasRoom(Integer roomNumber) {
        return roomMap.containsKey(roomNumber); // Map containsKey
    }
    
    public boolean hasCustomer(String customerId) {
        return customerMap.containsKey(customerId);
    }
    
    // Demonstrate collection bulk operations
    public void addAllRooms(Collection<Room> newRooms) {
        // Demonstrate addAll method
        for (Room room : newRooms) {
            addRoom(room);
        }
    }
    
    public void removeAllBookings(Predicate<Booking> condition) {
        // Demonstrate removeIf with predicate
        bookings.removeIf(condition);
    }
    
    // Demonstrate collection conversion
    public Set<RoomType> getAvailableRoomTypes() {
        // Convert to Set to get unique room types
        return rooms.stream()
                .map(Room::getRoomType)
                .collect(Collectors.toSet());
    }
    
    public Map<RoomType, Long> getRoomCountByType() {
        // Demonstrate grouping and counting
        return rooms.stream()
                .collect(Collectors.groupingBy(Room::getRoomType, Collectors.counting()));
    }
    
    public Map<String, Double> getTotalRevenueByRoomType() {
        // Demonstrate complex stream operations
        return bookings.stream()
                .filter(Booking::getIsActive)
                .collect(Collectors.groupingBy(
                        booking -> booking.getRoom().getRoomType().getDisplayName(),
                        Collectors.summingDouble(Booking::getTotalAmount)
                ));
    }
    
    // Data persistence methods
    public void saveData() {
        try {
            FileIOManager.createDirectoryIfNotExists("data");
            try {
                FileIOManager.serializeList(ROOMS_FILE, (List<java.io.Serializable>) (List<?>) rooms);
                FileIOManager.serializeList(CUSTOMERS_FILE, (List<java.io.Serializable>) (List<?>) customers);
                FileIOManager.serializeList(BOOKINGS_FILE, (List<java.io.Serializable>) (List<?>) bookings);
            } catch (Exception e) {
                System.err.println("Serialization error: " + e.getMessage());
                // Fallback: save data manually
                saveDataManually();
            }
            System.out.println("All data saved successfully");
        } catch (Exception e) {
            System.err.println("Error saving data: " + e.getMessage());
        }
    }
    
    private void loadData() {
        try {
            if (FileIOManager.fileExists(ROOMS_FILE)) {
                List<Serializable> loadedSerializable = FileIOManager.deserializeList(ROOMS_FILE);
                List<Room> loadedRooms = new ArrayList<>();
                for (Serializable obj : loadedSerializable) {
                    loadedRooms.add((Room) obj);
                }
                rooms.addAll(loadedRooms);
                // Rebuild maps
                for (Room room : loadedRooms) {
                    roomMap.put(room.getRoomNumber(), room);
                    uniqueRoomNumbers.add(room.getRoomNumber().toString());
                }
            }
            
            if (FileIOManager.fileExists(CUSTOMERS_FILE)) {
                List<Serializable> loadedSerializable = FileIOManager.deserializeList(CUSTOMERS_FILE);
                List<Customer> loadedCustomers = new ArrayList<>();
                for (Serializable obj : loadedSerializable) {
                    loadedCustomers.add((Customer) obj);
                }
                customers.addAll(loadedCustomers);
                // Rebuild map
                for (Customer customer : loadedCustomers) {
                    customerMap.put(customer.getId(), customer);
                }
            }
            
            if (FileIOManager.fileExists(BOOKINGS_FILE)) {
                List<Serializable> loadedSerializable = FileIOManager.deserializeList(BOOKINGS_FILE);
                List<Booking> loadedBookings = new ArrayList<>();
                for (Serializable obj : loadedSerializable) {
                    loadedBookings.add((Booking) obj);
                }
                bookings.addAll(loadedBookings);
            }
            
            System.out.println("Data loaded successfully");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading data: " + e.getMessage());
        }
    }
    
    // Manual data saving as fallback
    private void saveDataManually() {
        try {
            // Save each object individually
            for (Room room : rooms) {
                FileIOManager.serializeObject(ROOMS_FILE + "_" + room.getRoomNumber(), room);
            }
            for (Customer customer : customers) {
                FileIOManager.serializeObject(CUSTOMERS_FILE + "_" + customer.getId(), customer);
            }
            for (Booking booking : bookings) {
                FileIOManager.serializeObject(BOOKINGS_FILE + "_" + booking.getBookingId(), booking);
            }
            System.out.println("Data saved manually using individual object serialization");
        } catch (IOException e) {
            System.err.println("Error in manual save: " + e.getMessage());
        }
    }
    
    // Demonstrate collection utilities
    public void clearAllData() {
        rooms.clear();
        customers.clear();
        bookings.clear();
        completedBookings.clear();
        uniqueRoomNumbers.clear();
        customerMap.clear();
        roomMap.clear();
    }
    
    public boolean isEmpty() {
        return rooms.isEmpty() && customers.isEmpty() && bookings.isEmpty();
    }
    
    // Statistics methods
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalRooms", rooms.size());
        stats.put("availableRooms", getAvailableRooms().size());
        stats.put("totalCustomers", customers.size());
        stats.put("activeBookings", getActiveBookings().size());
        
        // Calculate total revenue from both active and completed bookings
        double activeRevenue = bookings.stream()
                .filter(Booking::getIsActive)
                .mapToDouble(Booking::getTotalAmount)
                .sum();
        
        double completedRevenue = completedBookings.stream()
                .mapToDouble(Booking::getTotalAmount)
                .sum();
        
        double totalRevenue = activeRevenue + completedRevenue;
        stats.put("totalRevenue", totalRevenue);
        stats.put("completedBookings", completedBookings.size());
        
        System.out.println("DEBUG: Statistics - Active Revenue: $" + activeRevenue + 
                          ", Completed Revenue: $" + completedRevenue + 
                          ", Total Revenue: $" + totalRevenue);
        
        return stats;
    }
}
