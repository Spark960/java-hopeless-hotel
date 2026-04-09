package com.hotel.view;

import com.hotel.controller.HotelController;
import com.hotel.model.Booking;
import com.hotel.service.HotelDataService;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.geometry.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.stage.Stage;
import javafx.scene.Scene;

import java.text.DecimalFormat;

/**
 * Billing Management View demonstrating JavaFX components and billing features
 */
public class BillingManagementView {
    private final HotelController controller;
    private final HotelDataService hotelDataService;
    
    private TableView<Booking> billingTable;
    private TextField totalRevenueField;
    private TextField activeBookingsField;
    private TextField averageBookingField;
    
    public BillingManagementView(HotelController controller, HotelDataService hotelDataService) {
        this.controller = controller;
        this.hotelDataService = hotelDataService;
    }
    
    public VBox createView() {
        VBox mainContainer = new VBox(10);
        mainContainer.setPadding(new Insets(20));
        
        // Title
        Label titleLabel = new Label("Billing Management");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        
        // Statistics section
        VBox statsSection = createStatisticsSection();
        
        // Table section
        VBox tableSection = createBillingTableSection();
        
        // Button section
        HBox buttonSection = createButtonSection();
        
        mainContainer.getChildren().addAll(titleLabel, statsSection, new Separator(), 
                                          tableSection, buttonSection);
        
        return mainContainer;
    }
    
    private VBox createStatisticsSection() {
        VBox statsContainer = new VBox(10);
        statsContainer.setPadding(new Insets(20));
        statsContainer.setStyle("-fx-background-color: #f0f8ff; -fx-border-color: #4682b4; -fx-border-radius: 5;");
        
        Label statsTitle = new Label("Billing Statistics");
        statsTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #4682b4;");
        
        GridPane statsGrid = new GridPane();
        statsGrid.setHgap(20);
        statsGrid.setVgap(10);
        
        Label totalRevenueLabel = new Label("Total Revenue:");
        totalRevenueField = new TextField();
        totalRevenueField.setEditable(false);
        totalRevenueField.setStyle("-fx-background-color: white; -fx-font-weight: bold;");
        
        Label activeBookingsLabel = new Label("Active Bookings:");
        activeBookingsField = new TextField();
        activeBookingsField.setEditable(false);
        activeBookingsField.setStyle("-fx-background-color: white; -fx-font-weight: bold;");
        
        Label averageBookingLabel = new Label("Average Booking Value:");
        averageBookingField = new TextField();
        averageBookingField.setEditable(false);
        averageBookingField.setStyle("-fx-background-color: white; -fx-font-weight: bold;");
        
        statsGrid.add(totalRevenueLabel, 0, 0);
        statsGrid.add(totalRevenueField, 1, 0);
        statsGrid.add(activeBookingsLabel, 0, 1);
        statsGrid.add(activeBookingsField, 1, 1);
        statsGrid.add(averageBookingLabel, 0, 2);
        statsGrid.add(averageBookingField, 1, 2);
        
        statsContainer.getChildren().addAll(statsTitle, statsGrid);
        
        return statsContainer;
    }
    
    private VBox createBillingTableSection() {
        VBox tableContainer = new VBox(10);
        
        // Table title
        Label tableTitle = new Label("Active Bookings");
        tableTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        // Filter section
        HBox filterSection = createFilterSection();
        
        // Create table
        billingTable = createBillingTable();
        
        tableContainer.getChildren().addAll(tableTitle, filterSection, billingTable);
        
        return tableContainer;
    }
    
    private HBox createFilterSection() {
        HBox filterBox = new HBox(10);
        filterBox.setAlignment(Pos.CENTER_LEFT);
        
        Label filterLabel = new Label("Filter by Room Type:");
        ComboBox<String> filterComboBox = new ComboBox<>();
        filterComboBox.setItems(FXCollections.observableArrayList(
            "All Types", "Single", "Double", "Deluxe", "Suite"));
        filterComboBox.setValue("All Types");
        
        Button filterButton = new Button("Apply Filter");
        filterButton.setOnAction(e -> applyFilter(filterComboBox.getValue()));
        
        Button exportButton = new Button("Export Billing Report");
        exportButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        exportButton.setOnAction(e -> exportBillingReport());
        
        filterBox.getChildren().addAll(filterLabel, filterComboBox, filterButton, new Separator(), exportButton);
        
        return filterBox;
    }
    
    private TableView<Booking> createBillingTable() {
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
        
        TableColumn<Booking, Integer> daysCol = new TableColumn<>("Days");
        daysCol.setCellValueFactory(cellData -> 
            new SimpleObjectProperty<>(cellData.getValue().getNumberOfDays()));
        
        TableColumn<Booking, Double> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(cellData -> 
            new SimpleObjectProperty<>(cellData.getValue().getTotalAmount()));
        
        TableColumn<Booking, String> checkInCol = new TableColumn<>("Check-in");
        checkInCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getCheckInDate().toString()));
        
        TableColumn<Booking, String> checkOutCol = new TableColumn<>("Check-out");
        checkOutCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getCheckOutDate().toString()));
        
        table.getColumns().addAll(bookingIdCol, customerCol, roomCol, roomTypeCol, 
                                daysCol, amountCol, checkInCol, checkOutCol);
        
        // Set table properties
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(300);
        
        // Load data - defer to avoid initialization issues
        Platform.runLater(this::refreshBillingTable);
        
        return table;
    }
    
    private HBox createButtonSection() {
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        
        Button refreshButton = new Button("Refresh");
        refreshButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
        refreshButton.setOnAction(e -> refreshBillingTable());
        
        Button calculateButton = new Button("Calculate Statistics");
        calculateButton.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white;");
        calculateButton.setOnAction(e -> calculateStatistics());
        
        Button printButton = new Button("Print Report");
        printButton.setStyle("-fx-background-color: #9C27B0; -fx-text-fill: white;");
        printButton.setOnAction(e -> printReport());
        
        buttonBox.getChildren().addAll(refreshButton, calculateButton, printButton);
        
        return buttonBox;
    }
    
    private void applyFilter(String filterType) {
        ObservableList<Booking> filteredBookings = FXCollections.observableArrayList(
            hotelDataService.getActiveBookings());
        
        if (!"All Types".equals(filterType)) {
            filteredBookings.removeIf(booking -> 
                !booking.getRoom().getRoomType().getDisplayName().equals(filterType));
        }
        
        billingTable.setItems(filteredBookings);
    }
    
    private void calculateStatistics() {
        var stats = hotelDataService.getStatistics();
        DecimalFormat df = new DecimalFormat("#,##0.00");
        
        Double totalRevenue = (Double) stats.get("totalRevenue");
        Integer activeBookings = (Integer) stats.get("activeBookings");
        
        totalRevenueField.setText("$" + df.format(totalRevenue));
        activeBookingsField.setText(activeBookings.toString());
        
        if (activeBookings > 0) {
            Double average = totalRevenue / activeBookings;
            averageBookingField.setText("$" + df.format(average));
        } else {
            averageBookingField.setText("$0.00");
        }
    }
    
    private void exportBillingReport() {
        StringBuilder report = new StringBuilder();
        report.append("BILLING REPORT\n");
        report.append("==============\n\n");
        
        DecimalFormat df = new DecimalFormat("#,##0.00");
        var stats = hotelDataService.getStatistics();
        
        report.append("Total Revenue: $").append(df.format(stats.get("totalRevenue"))).append("\n");
        report.append("Active Bookings: ").append(stats.get("activeBookings")).append("\n");
        report.append("Total Rooms: ").append(stats.get("totalRooms")).append("\n");
        report.append("Available Rooms: ").append(stats.get("availableRooms")).append("\n\n");
        
        report.append("ACTIVE BOOKINGS:\n");
        report.append("---------------\n");
        
        for (Booking booking : hotelDataService.getActiveBookings()) {
            report.append("ID: ").append(booking.getBookingId()).append("\n");
            report.append("Customer: ").append(booking.getCustomer().getName()).append("\n");
            report.append("Room: ").append(booking.getRoom().getRoomNumber()).append("\n");
            report.append("Type: ").append(booking.getRoom().getRoomType().getDisplayName()).append("\n");
            report.append("Days: ").append(booking.getNumberOfDays()).append("\n");
            report.append("Amount: $").append(df.format(booking.getTotalAmount())).append("\n");
            report.append("Check-in: ").append(booking.getCheckInDate()).append("\n");
            report.append("Check-out: ").append(booking.getCheckOutDate()).append("\n");
            report.append("-------------------\n");
        }
        
        // Create a text area to show the report
        TextArea reportArea = new TextArea(report.toString());
        reportArea.setEditable(false);
        reportArea.setWrapText(true);
        reportArea.setPrefHeight(400);
        
        ScrollPane scrollPane = new ScrollPane(reportArea);
        
        Stage reportStage = new Stage();
        reportStage.setTitle("Billing Report");
        reportStage.setScene(new Scene(scrollPane, 600, 500));
        reportStage.show();
    }
    
    private void printReport() {
        showAlert(Alert.AlertType.INFORMATION, "Print Report", 
                 "Print functionality would be implemented here.\n" +
                 "In a real application, this would send the report to a printer.");
    }
    
    public void refreshBillingTable() {
        ObservableList<Booking> bookings = FXCollections.observableArrayList(
            hotelDataService.getActiveBookings());
        billingTable.setItems(bookings);
        calculateStatistics();
    }
    
    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
