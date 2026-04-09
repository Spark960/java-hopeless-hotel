package com.hotel.view;

import com.hotel.controller.HotelController;
import com.hotel.model.Room;
import com.hotel.model.RoomType;
import com.hotel.service.HotelDataService;
import javafx.application.Platform;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 * Room Management View demonstrating JavaFX components and layouts
 */
public class RoomManagementView {
    private final HotelController controller;
    private final HotelDataService hotelDataService;
    
    private TableView<Room> roomTable;
    private TextField roomNumberField;
    private ComboBox<RoomType> roomTypeComboBox;
    private TextField priceField;
    private TextField descriptionField;
    
    public RoomManagementView(HotelController controller, HotelDataService hotelDataService) {
        this.controller = controller;
        this.hotelDataService = hotelDataService;
        if (this.hotelDataService == null) {
            throw new IllegalArgumentException("HotelDataService cannot be null");
        }
    }
    
    public VBox createView() {
        if (hotelDataService == null) {
            throw new RuntimeException("hotelDataService is null in createView");
        }
        if (controller == null) {
            throw new RuntimeException("controller is null in createView");
        }
        
        VBox mainContainer = new VBox(10);
        mainContainer.setPadding(new Insets(20));
        
        // Title
        Label titleLabel = new Label("Room Management");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        
        // Form section
        GridPane formGrid = createRoomForm();
        
        // Table section
        VBox tableSection = createRoomTableSection();
        
        // Button section
        HBox buttonSection = createButtonSection();
        
        mainContainer.getChildren().addAll(titleLabel, formGrid, new Separator(), tableSection, buttonSection);
        
        return mainContainer;
    }
    
    private GridPane createRoomForm() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.setStyle("-fx-background-color: #f9f9f9; -fx-border-color: #ddd; -fx-border-radius: 5;");
        
        // Form fields
        Label roomNumberLabel = new Label("Room Number:");
        roomNumberField = new TextField();
        roomNumberField.setPromptText("Enter room number");
        
        Label roomTypeLabel = new Label("Room Type:");
        roomTypeComboBox = new ComboBox<>();
        roomTypeComboBox.setItems(FXCollections.observableArrayList(RoomType.values()));
        roomTypeComboBox.setPromptText("Select room type");
        
        Label priceLabel = new Label("Price per Day:");
        priceField = new TextField();
        priceField.setPromptText("Enter price per day");
        
        Label descriptionLabel = new Label("Description:");
        descriptionField = new TextField();
        descriptionField.setPromptText("Enter room description");
        
        // Add to grid
        grid.add(roomNumberLabel, 0, 0);
        grid.add(roomNumberField, 1, 0);
        grid.add(roomTypeLabel, 0, 1);
        grid.add(roomTypeComboBox, 1, 1);
        grid.add(priceLabel, 0, 2);
        grid.add(priceField, 1, 2);
        grid.add(descriptionLabel, 0, 3);
        grid.add(descriptionField, 1, 3);
        
        return grid;
    }
    
    private VBox createRoomTableSection() {
        if (hotelDataService == null) {
            throw new RuntimeException("hotelDataService is null in createRoomTableSection");
        }
        
        VBox tableContainer = new VBox(10);
        
        // Table title
        Label tableTitle = new Label("Room List");
        tableTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        // Create table
        roomTable = createRoomTable();
        
        // Filter section
        HBox filterSection = createFilterSection();
        
        tableContainer.getChildren().addAll(tableTitle, filterSection, roomTable);
        
        return tableContainer;
    }
    
    private TableView<Room> createRoomTable() {
        if (hotelDataService == null) {
            throw new RuntimeException("hotelDataService is null in createRoomTable");
        }
        
        TableView<Room> table = new TableView<>();
        
        // Columns
        TableColumn<Room, Integer> roomNumberCol = new TableColumn<>("Room Number");
        roomNumberCol.setCellValueFactory(cellData -> 
            new SimpleObjectProperty<>(cellData.getValue().getRoomNumber()));
        
        TableColumn<Room, String> roomTypeCol = new TableColumn<>("Room Type");
        roomTypeCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getRoomType().getDisplayName()));
        
        TableColumn<Room, Double> priceCol = new TableColumn<>("Price/Day");
        priceCol.setCellValueFactory(cellData -> 
            new SimpleObjectProperty<>(cellData.getValue().getPricePerDay()));
        
        TableColumn<Room, String> descriptionCol = new TableColumn<>("Description");
        descriptionCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getDescription()));
        
        TableColumn<Room, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(
                cellData.getValue().getIsAvailable() ? "Available" : "Occupied"));
        
        table.getColumns().addAll(roomNumberCol, roomTypeCol, priceCol, descriptionCol, statusCol);
        
        // Set table properties
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(300);
        
        // Load data - defer to avoid initialization issues
        Platform.runLater(this::refreshRoomTable);
        
        return table;
    }
    
    private HBox createFilterSection() {
        HBox filterBox = new HBox(10);
        filterBox.setAlignment(Pos.CENTER_LEFT);
        
        Label filterLabel = new Label("Filter:");
        ComboBox<String> filterComboBox = new ComboBox<>();
        filterComboBox.setItems(FXCollections.observableArrayList(
            "All Rooms", "Available Rooms", "Occupied Rooms"));
        filterComboBox.setValue("All Rooms");
        
        Button filterButton = new Button("Apply Filter");
        filterButton.setOnAction(e -> applyFilter(filterComboBox.getValue()));
        
        filterBox.getChildren().addAll(filterLabel, filterComboBox, filterButton);
        
        return filterBox;
    }
    
    private HBox createButtonSection() {
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        
        Button addButton = new Button("Add Room");
        addButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        addButton.setOnAction(e -> addRoom());
        
        Button deleteButton = new Button("Delete Room");
        deleteButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");
        deleteButton.setOnAction(e -> deleteRoom());
        
        Button clearButton = new Button("Clear Form");
        clearButton.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white;");
        clearButton.setOnAction(e -> clearForm());
        
        Button refreshButton = new Button("Refresh");
        refreshButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
        refreshButton.setOnAction(e -> refreshRoomTable());
        
        Button sortByNumberButton = new Button("Sort by Number");
        sortByNumberButton.setStyle("-fx-background-color: #607D8B; -fx-text-fill: white;");
        sortByNumberButton.setOnAction(e -> sortByRoomNumber());
        
        Button sortByPriceButton = new Button("Sort by Price");
        sortByPriceButton.setStyle("-fx-background-color: #795548; -fx-text-fill: white;");
        sortByPriceButton.setOnAction(e -> sortByPrice());
        
        buttonBox.getChildren().addAll(addButton, deleteButton, clearButton, refreshButton, sortByNumberButton, sortByPriceButton);
        
        return buttonBox;
    }
    
    private void addRoom() {
        try {
            String roomNumberText = roomNumberField.getText().trim();
            RoomType roomType = roomTypeComboBox.getValue();
            String priceText = priceField.getText().trim();
            String description = descriptionField.getText().trim();
            
            if (roomNumberText.isEmpty() || roomType == null || priceText.isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Validation Error", 
                         "Please fill in all required fields.");
                return;
            }
            
            Integer roomNumber = Integer.parseInt(roomNumberText);
            Double price = Double.parseDouble(priceText);
            
            controller.addRoom(roomNumber, roomType, price, description);
            clearForm();
            
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Input Error", 
                     "Please enter valid numeric values for room number and price.");
        }
    }
    
    private void deleteRoom() {
        Room selectedRoom = roomTable.getSelectionModel().getSelectedItem();
        if (selectedRoom == null) {
            showAlert(Alert.AlertType.WARNING, "Selection Error", 
                     "Please select a room to delete.");
            return;
        }
        
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Confirm Delete");
        confirmAlert.setHeaderText("Delete Room");
        confirmAlert.setContentText("Are you sure you want to delete room " + 
                                   selectedRoom.getRoomNumber() + "?");
        
        if (confirmAlert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            controller.deleteRoom(selectedRoom.getRoomNumber());
        }
    }
    
    private void clearForm() {
        roomNumberField.clear();
        roomTypeComboBox.setValue(null);
        priceField.clear();
        descriptionField.clear();
    }
    
    private void applyFilter(String filterType) {
        ObservableList<Room> filteredRooms = FXCollections.observableArrayList();
        
        switch (filterType) {
            case "Available Rooms":
                filteredRooms.addAll(hotelDataService.getAvailableRooms());
                break;
            case "Occupied Rooms":
                hotelDataService.getAllRooms().stream()
                    .filter(room -> !room.getIsAvailable())
                    .forEach(filteredRooms::add);
                break;
            default:
                filteredRooms.addAll(hotelDataService.getAllRooms());
                break;
        }
        
        roomTable.setItems(filteredRooms);
    }
    
    public void refreshRoomTable() {
        // Force complete refresh by creating new observable list
        ObservableList<Room> rooms = FXCollections.observableArrayList(hotelDataService.getAllRooms());
        
        // Clear current items and set new list to force table refresh
        roomTable.getItems().clear();
        roomTable.setItems(rooms);
        
        // Debug output to track room availability
        System.out.println("DEBUG: Room table refreshed - Total rooms: " + rooms.size());
        for (Room room : rooms) {
            System.out.println("DEBUG: Room " + room.getRoomNumber() + " - Available: " + room.getIsAvailable());
        }
    }
    
    private void sortByRoomNumber() {
        hotelDataService.sortRoomsByNumber();
        refreshRoomTable();
    }
    
    private void sortByPrice() {
        hotelDataService.sortRoomsByPrice();
        refreshRoomTable();
    }
    
    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
