package com.hotel.view;

import com.hotel.controller.HotelController;
import com.hotel.model.Booking;
import com.hotel.model.Customer;
import com.hotel.model.Room;
import com.hotel.model.RoomType;
import com.hotel.service.HotelDataService;
import javafx.application.Platform;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.geometry.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.control.DatePicker;

import java.time.LocalDate;

/**
 * Booking Management View demonstrating JavaFX components
 */
public class BookingManagementView {
    private final HotelController controller;
    private final HotelDataService hotelDataService;
    
    private TableView<Booking> bookingTable;
    private ComboBox<String> customerComboBox;
    private ComboBox<Integer> roomComboBox;
    private DatePicker checkInDatePicker;
    private DatePicker checkOutDatePicker;
    
    public BookingManagementView(HotelController controller, HotelDataService hotelDataService) {
        this.controller = controller;
        this.hotelDataService = hotelDataService;
    }
    
    public VBox createView() {
        VBox mainContainer = new VBox(10);
        mainContainer.setPadding(new Insets(20));
        
        // Title
        Label titleLabel = new Label("Booking Management");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        
        // Form section
        GridPane formGrid = createBookingForm();
        
        // Table section
        VBox tableSection = createBookingTableSection();
        
        // Button section
        HBox buttonSection = createButtonSection();
        
        mainContainer.getChildren().addAll(titleLabel, formGrid, new Separator(), 
                                          tableSection, buttonSection);
        
        return mainContainer;
    }
    
    private GridPane createBookingForm() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.setStyle("-fx-background-color: #f9f9f9; -fx-border-color: #ddd; -fx-border-radius: 5;");
        
        // Form fields
        Label customerLabel = new Label("Customer:");
        customerComboBox = new ComboBox<>();
        customerComboBox.setPromptText("Select customer");
        refreshCustomerComboBox();
        
        Label roomLabel = new Label("Room:");
        roomComboBox = new ComboBox<>();
        roomComboBox.setPromptText("Select available room");
        refreshRoomComboBox();
        
        Label checkInLabel = new Label("Check-in Date:");
        checkInDatePicker = new DatePicker();
        checkInDatePicker.setValue(LocalDate.now());
        
        Label checkOutLabel = new Label("Check-out Date:");
        checkOutDatePicker = new DatePicker();
        checkOutDatePicker.setValue(LocalDate.now().plusDays(1));
        
        // Add to grid
        grid.add(customerLabel, 0, 0);
        grid.add(customerComboBox, 1, 0);
        grid.add(roomLabel, 0, 1);
        grid.add(roomComboBox, 1, 1);
        grid.add(checkInLabel, 0, 2);
        grid.add(checkInDatePicker, 1, 2);
        grid.add(checkOutLabel, 0, 3);
        grid.add(checkOutDatePicker, 1, 3);
        
        return grid;
    }
    
    private VBox createBookingTableSection() {
        VBox tableContainer = new VBox(10);
        
        // Table title
        Label tableTitle = new Label("Booking List");
        tableTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        // Filter section
        HBox filterSection = createFilterSection();
        
        // Create table
        bookingTable = createBookingTable();
        
        tableContainer.getChildren().addAll(tableTitle, filterSection, bookingTable);
        
        return tableContainer;
    }
    
    private HBox createFilterSection() {
        HBox filterBox = new HBox(10);
        filterBox.setAlignment(Pos.CENTER_LEFT);
        
        Label filterLabel = new Label("Filter:");
        ComboBox<String> filterComboBox = new ComboBox<>();
        filterComboBox.setItems(FXCollections.observableArrayList(
            "All Bookings", "Active Bookings", "Cancelled Bookings"));
        filterComboBox.setValue("All Bookings");
        
        Button filterButton = new Button("Apply Filter");
        filterButton.setOnAction(e -> applyFilter(filterComboBox.getValue()));
        
        filterBox.getChildren().addAll(filterLabel, filterComboBox, filterButton);
        
        return filterBox;
    }
    
    private TableView<Booking> createBookingTable() {
        TableView<Booking> table = new TableView<>();
        
        // Columns
        TableColumn<Booking, String> bookingIdCol = new TableColumn<>("Booking ID");
        bookingIdCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getBookingId()));
        
        TableColumn<Booking, String> customerCol = new TableColumn<>("Customer");
        customerCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getCustomer().getName()));
        
        TableColumn<Booking, Integer> roomCol = new TableColumn<>("Room");
        roomCol.setCellValueFactory(cellData -> 
            new SimpleObjectProperty<>(cellData.getValue().getRoom().getRoomNumber()));
        
        TableColumn<Booking, String> roomTypeCol = new TableColumn<>("Room Type");
        roomTypeCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getRoom().getRoomType().getDisplayName()));
        
        TableColumn<Booking, String> checkInCol = new TableColumn<>("Check-in");
        checkInCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getCheckInDate().toString()));
        
        TableColumn<Booking, String> checkOutCol = new TableColumn<>("Check-out");
        checkOutCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getCheckOutDate().toString()));
        
        TableColumn<Booking, Integer> daysCol = new TableColumn<>("Days");
        daysCol.setCellValueFactory(cellData -> 
            new SimpleObjectProperty<>(cellData.getValue().getNumberOfDays()));
        
        TableColumn<Booking, Double> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(cellData -> 
            new SimpleObjectProperty<>(cellData.getValue().getTotalAmount()));
        
        TableColumn<Booking, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(
                cellData.getValue().getIsActive() ? "Active" : "Cancelled"));
        
        table.getColumns().addAll(bookingIdCol, customerCol, roomCol, roomTypeCol, 
                                checkInCol, checkOutCol, daysCol, amountCol, statusCol);
        
        // Set table properties
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(300);
        
        // Load data - defer to avoid initialization issues
        Platform.runLater(this::refreshBookingTable);
        
        return table;
    }
    
    private HBox createButtonSection() {
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        
        Button createButton = new Button("Create Booking");
        createButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        createButton.setOnAction(e -> createBooking());
        
        Button cancelButton = new Button("Cancel Booking");
        cancelButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");
        cancelButton.setOnAction(e -> cancelBooking());
        
        Button checkoutButton = new Button("Checkout");
        checkoutButton.setStyle("-fx-background-color: #9C27B0; -fx-text-fill: white;");
        checkoutButton.setOnAction(e -> checkoutBooking());
        
        Button clearButton = new Button("Clear Form");
        clearButton.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white;");
        clearButton.setOnAction(e -> clearForm());
        
        Button refreshButton = new Button("Refresh");
        refreshButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
        refreshButton.setOnAction(e -> refreshBookingTable());
        
        buttonBox.getChildren().addAll(createButton, cancelButton, checkoutButton, clearButton, refreshButton);
        
        return buttonBox;
    }
    
    private void createBooking() {
        try {
            String selectedCustomer = customerComboBox.getValue();
            String customerId = null;
            
            // Extract customer ID from the ComboBox selection (format: "ID - Name")
            if (selectedCustomer != null && selectedCustomer.contains(" - ")) {
                customerId = selectedCustomer.substring(0, selectedCustomer.indexOf(" - "));
            }
            
            Integer roomNumber = roomComboBox.getValue();
            LocalDate checkIn = checkInDatePicker.getValue();
            LocalDate checkOut = checkOutDatePicker.getValue();
            
            // Enhanced validation
            if (selectedCustomer == null || selectedCustomer.trim().isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Validation Error", 
                         "Please select a customer from the dropdown.");
                return;
            }
            
            if (customerId == null || customerId.trim().isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Validation Error", 
                         "Invalid customer selection format.");
                return;
            }
            
            if (roomNumber == null) {
                showAlert(Alert.AlertType.ERROR, "Validation Error", 
                         "Please select a room from the dropdown.");
                return;
            }
            
            if (checkIn == null) {
                showAlert(Alert.AlertType.ERROR, "Validation Error", 
                         "Please select a check-in date.");
                return;
            }
            
            if (checkOut == null) {
                showAlert(Alert.AlertType.ERROR, "Validation Error", 
                         "Please select a check-out date.");
                return;
            }
            
            // Date validation
            if (checkIn.isAfter(checkOut)) {
                showAlert(Alert.AlertType.ERROR, "Validation Error", 
                         "Check-in date must be before or equal to check-out date.");
                return;
            }
            
            if (checkIn.isBefore(LocalDate.now())) {
                showAlert(Alert.AlertType.ERROR, "Validation Error", 
                         "Check-in date cannot be in the past.");
                return;
            }
            
            if (checkIn.equals(checkOut)) {
                showAlert(Alert.AlertType.WARNING, "Warning", 
                         "Check-in and check-out dates are the same. Booking will be for 0 days.");
            }
            
            controller.createBooking(customerId, roomNumber, checkIn, checkOut);
            clearForm();
            
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "System Error", 
                     "An unexpected error occurred while creating booking: " + e.getMessage());
            System.err.println("Booking creation error: " + e.toString());
            e.printStackTrace();
        }
    }
    
    private void cancelBooking() {
        Booking selectedBooking = bookingTable.getSelectionModel().getSelectedItem();
        if (selectedBooking == null) {
            showAlert(Alert.AlertType.WARNING, "Selection Error", 
                     "Please select a booking to cancel.");
            return;
        }
        
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Confirm Cancel");
        confirmAlert.setHeaderText("Cancel Booking");
        confirmAlert.setContentText("Are you sure you want to cancel booking " + 
                                   selectedBooking.getBookingId() + "?");
        
        if (confirmAlert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            controller.cancelBooking(selectedBooking.getBookingId());
        }
    }
    
    private void checkoutBooking() {
        Booking selectedBooking = bookingTable.getSelectionModel().getSelectedItem();
        if (selectedBooking == null) {
            showAlert(Alert.AlertType.WARNING, "Selection Error", 
                     "Please select a booking to checkout.");
            return;
        }
        
        if (!selectedBooking.getIsActive()) {
            showAlert(Alert.AlertType.WARNING, "Invalid Operation", 
                     "This booking is already cancelled or checked out.");
            return;
        }
        
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Confirm Checkout");
        confirmAlert.setHeaderText("Checkout Booking");
        confirmAlert.setContentText("Are you sure you want to checkout booking " + 
                                   selectedBooking.getBookingId() + "?\n" +
                                   "Customer: " + selectedBooking.getCustomer().getName() + "\n" +
                                   "Room: " + selectedBooking.getRoom().getRoomNumber() + "\n" +
                                   "Total Amount: $" + String.format("%.2f", selectedBooking.getTotalAmount()));
        
        if (confirmAlert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            controller.checkoutBooking(selectedBooking.getBookingId());
        }
    }
    
    private void clearForm() {
        customerComboBox.setValue(null);
        roomComboBox.setValue(null);
        checkInDatePicker.setValue(LocalDate.now());
        checkOutDatePicker.setValue(LocalDate.now().plusDays(1));
    }
    
    private void applyFilter(String filterType) {
        ObservableList<Booking> filteredBookings = FXCollections.observableArrayList();
        
        switch (filterType) {
            case "Active Bookings":
                filteredBookings.addAll(hotelDataService.getActiveBookings());
                break;
            case "Cancelled Bookings":
                hotelDataService.getAllBookings().stream()
                    .filter(booking -> !booking.getIsActive())
                    .forEach(filteredBookings::add);
                break;
            default:
                filteredBookings.addAll(hotelDataService.getAllBookings());
                break;
        }
        
        bookingTable.setItems(filteredBookings);
    }
    
    private void refreshCustomerComboBox() {
        ObservableList<String> customers = FXCollections.observableArrayList();
        for (Customer customer : hotelDataService.getAllCustomers()) {
            customers.add(customer.getId() + " - " + customer.getName());
        }
        customerComboBox.setItems(customers);
    }
    
    private void refreshRoomComboBox() {
        ObservableList<Integer> availableRooms = FXCollections.observableArrayList();
        for (Room room : hotelDataService.getAvailableRooms()) {
            availableRooms.add(room.getRoomNumber());
        }
        roomComboBox.setItems(availableRooms);
    }
    
    public void refreshBookingTable() {
        ObservableList<Booking> bookings = FXCollections.observableArrayList(
            hotelDataService.getAllBookings());
        bookingTable.setItems(bookings);
        // Also refresh the dropdowns to show updated data
        refreshRoomComboBox();
        refreshCustomerComboBox();
    }
    
    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
