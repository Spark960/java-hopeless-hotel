package com.hotel.controller;

import com.hotel.model.*;
import com.hotel.service.HotelDataService;
import com.hotel.util.BackgroundTaskManager;
import com.hotel.view.RoomManagementView;
import com.hotel.view.CustomerManagementView;
import com.hotel.view.BookingManagementView;
import com.hotel.view.BillingManagementView;
import com.hotel.view.ReportsView;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Controller class managing the hotel operations and GUI interactions
 */
public class HotelController {
    private final HotelDataService hotelDataService;
    private final BackgroundTaskManager taskManager;
    
    private RoomManagementView roomView;
    private CustomerManagementView customerView;
    private BookingManagementView bookingView;
    private BillingManagementView billingView;
    private ReportsView reportsView;
    
    public HotelController(HotelDataService hotelDataService) {
        this.hotelDataService = hotelDataService;
        this.taskManager = BackgroundTaskManager.getInstance();
        
        // Initialize views
        this.roomView = new RoomManagementView(this, hotelDataService);
        this.customerView = new CustomerManagementView(this, hotelDataService);
        this.bookingView = new BookingManagementView(this, hotelDataService);
        this.billingView = new BillingManagementView(this, hotelDataService);
        this.reportsView = new ReportsView(this, hotelDataService);
    }
    
    // View creation methods
    public Node createRoomManagementView() {
        return roomView.createView();
    }
    
    public Node createCustomerManagementView() {
        return customerView.createView();
    }
    
    public Node createBookingManagementView() {
        return bookingView.createView();
    }
    
    public Node createBillingManagementView() {
        return billingView.createView();
    }
    
    public Node createReportsView() {
        return reportsView.createView();
    }
    
    // Room management methods
    public boolean addRoom(Integer roomNumber, RoomType roomType, Double price, String description) {
        Room room = new Room(roomNumber, roomType, price, description);
        boolean success = hotelDataService.addRoom(room);
        if (success) {
            roomView.refreshRoomTable();
            bookingView.refreshBookingTable(); // This will refresh room dropdown
            showAlert(Alert.AlertType.INFORMATION, "Success", "Room added successfully!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to add room. Room number may already exist.");
        }
        return success;
    }
    
    public boolean deleteRoom(Integer roomNumber) {
        Room room = hotelDataService.findRoom(roomNumber);
        if (room != null && room.getIsAvailable()) {
            boolean success = hotelDataService.removeRoom(roomNumber);
            if (success) {
                roomView.refreshRoomTable();
                bookingView.refreshBookingTable(); // This will refresh room dropdown
                showAlert(Alert.AlertType.INFORMATION, "Success", "Room deleted successfully!");
            }
            return success;
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Cannot delete room. Room may be occupied or not found.");
            return false;
        }
    }
    
    // Customer management methods
    public boolean addCustomer(String name, String contactNumber, String email, String address) {
        String customerId = "CUST" + System.currentTimeMillis();
        Customer customer = new Customer(name, contactNumber, customerId, email, address);
        boolean success = hotelDataService.addCustomer(customer);
        if (success) {
            customerView.refreshCustomerTable();
            showAlert(Alert.AlertType.INFORMATION, "Success", "Customer added successfully!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to add customer. Customer ID may already exist.");
        }
        return success;
    }
    
    // Booking management methods
    public boolean createBooking(String customerId, Integer roomNumber, LocalDate checkIn, LocalDate checkOut) {
        // Debug: Print all available customers for troubleshooting
        System.out.println("DEBUG: Available customers:");
        for (Customer c : hotelDataService.getAllCustomers()) {
            System.out.println("  - ID: " + c.getId() + ", Name: " + c.getName());
        }
        
        Customer customer = hotelDataService.findCustomer(customerId);
        System.out.println("DEBUG: Looking for customer ID: " + customerId);
        System.out.println("DEBUG: Found customer: " + (customer != null ? customer.getName() : "NULL"));
        
        Room room = hotelDataService.findRoom(roomNumber);
        
        if (customer == null) {
            showAlert(Alert.AlertType.ERROR, "Error", "Customer not found!");
            return false;
        }
        
        if (room == null) {
            showAlert(Alert.AlertType.ERROR, "Error", "Room not found!");
            return false;
        }
        
        if (!room.getIsAvailable()) {
            showAlert(Alert.AlertType.ERROR, "Error", "Room is not available!");
            return false;
        }
        
        String bookingId = "BK" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Booking booking = new Booking(bookingId, customer, room, checkIn, checkOut);
        
        // Debug: Check room availability before booking
        System.out.println("DEBUG: Room " + roomNumber + " availability before booking: " + room.getIsAvailable());
        
        // Mark room as occupied
        boolean roomBooked = room.bookRoom();
        System.out.println("DEBUG: Room booking successful: " + roomBooked);
        System.out.println("DEBUG: Room " + roomNumber + " availability after booking: " + room.getIsAvailable());
        
        boolean success = hotelDataService.addBooking(booking);
        if (success) {
            bookingView.refreshBookingTable();
            roomView.refreshRoomTable();
            showAlert(Alert.AlertType.INFORMATION, "Success", "Booking created successfully!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to create booking.");
        }
        return success;
    }
    
    public boolean cancelBooking(String bookingId) {
        boolean success = hotelDataService.cancelBooking(bookingId);
        if (success) {
            bookingView.refreshBookingTable();
            roomView.refreshRoomTable();
            showAlert(Alert.AlertType.INFORMATION, "Success", "Booking cancelled successfully!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to cancel booking. Booking not found.");
        }
        return success;
    }
    
    public boolean checkoutBooking(String bookingId) {
        boolean success = hotelDataService.checkoutBooking(bookingId);
        if (success) {
            bookingView.refreshBookingTable();
            roomView.refreshRoomTable();
            customerView.refreshCustomerTable(); // Refresh customer table to show removal
            showAlert(Alert.AlertType.INFORMATION, "Success", "Booking checked out successfully!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to checkout booking. Booking not found.");
        }
        return success;
    }
    
    // Data management methods
    public void saveData() {
        taskManager.submitTask(() -> hotelDataService.saveData());
        showAlert(Alert.AlertType.INFORMATION, "Success", "Data saved successfully!");
    }
    
    public void loadData() {
        taskManager.submitTask(() -> {
            // Data is loaded automatically in HotelDataService constructor
            refreshAllViews();
        });
        showAlert(Alert.AlertType.INFORMATION, "Success", "Data loaded successfully!");
    }
    
    public void clearAllData() {
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Confirm Clear Data");
        confirmAlert.setHeaderText("Clear All Data");
        confirmAlert.setContentText("Are you sure you want to clear all data? This action cannot be undone.");
        
        if (confirmAlert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            hotelDataService.clearAllData();
            refreshAllViews();
            showAlert(Alert.AlertType.INFORMATION, "Success", "All data cleared successfully!");
        }
    }
    
    public void loadSampleData() {
        taskManager.submitTask(() -> {
            // Load sample rooms
            addRoom(101, RoomType.SINGLE, 100.0, "Cozy single room with city view");
            addRoom(102, RoomType.SINGLE, 100.0, "Quiet single room with garden view");
            addRoom(201, RoomType.DOUBLE, 150.0, "Spacious double room with balcony");
            addRoom(202, RoomType.DOUBLE, 150.0, "Comfortable double room with mountain view");
            addRoom(301, RoomType.DELUXE, 250.0, "Luxury deluxe room with ocean view");
            addRoom(302, RoomType.DELUXE, 250.0, "Premium deluxe room with suite amenities");
            addRoom(401, RoomType.SUITE, 400.0, "Presidential suite with panoramic views");
            addRoom(402, RoomType.SUITE, 400.0, "Executive suite with private lounge");
            
            // Load sample customers
            addCustomer("John Doe", "+1234567890", "john.doe@email.com", "123 Main St, City");
            addCustomer("Jane Smith", "+0987654321", "jane.smith@email.com", "456 Oak Ave, Town");
            addCustomer("Bob Johnson", "+1122334455", "bob.johnson@email.com", "789 Pine Rd, Village");
            
            // Load sample bookings
            Customer customer1 = hotelDataService.findCustomer("CUST" + (System.currentTimeMillis() - 1000));
            if (customer1 != null) {
                Room room1 = hotelDataService.findRoom(101);
                if (room1 != null) {
                    createBooking(customer1.getId(), room1.getRoomNumber(), 
                                LocalDate.now(), LocalDate.now().plusDays(3));
                }
            }
            
            refreshAllViews();
        });
        showAlert(Alert.AlertType.INFORMATION, "Success", "Sample data loaded successfully!");
    }
    
    // Utility methods
    private void refreshAllViews() {
        if (roomView != null) roomView.refreshRoomTable();
        if (customerView != null) customerView.refreshCustomerTable();
        if (bookingView != null) bookingView.refreshBookingTable();
        if (billingView != null) billingView.refreshBillingTable();
        if (reportsView != null) reportsView.refreshReports();
    }
    
    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    public void shutdown() {
        taskManager.shutdown();
    }
}
