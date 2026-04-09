package com.hotel;

import com.hotel.controller.HotelController;
import com.hotel.service.HotelDataService;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

/**
 * Main JavaFX Application demonstrating:
 * - JavaFX application structure
 * - Scene Builder components usage
 * - Different layouts (BorderPane, GridPane, VBox, HBox)
 * - Menu-driven interface
 */
public class HotelManagementApplication extends Application {
    
    private HotelDataService hotelDataService;
    private HotelController hotelController;
    
    @Override
    public void start(Stage primaryStage) {
        // Initialize services
        hotelDataService = new HotelDataService();
        hotelController = new HotelController(hotelDataService);
        
        // Create main layout
        BorderPane root = new BorderPane();
        
        // Create menu bar
        MenuBar menuBar = createMenuBar();
        
        // Create main content area
        TabPane tabPane = createMainTabPane();
        
        // Create status bar
        HBox statusBar = createStatusBar();
        
        // Set up layout
        root.setTop(menuBar);
        root.setCenter(tabPane);
        root.setBottom(statusBar);
        
        // Create scene with styling
        Scene scene = new Scene(root, 1200, 800);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        
        // Set up stage
        primaryStage.setTitle("Hotel Management System");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(800);
        primaryStage.setMinHeight(600);
        primaryStage.show();
        
        // Load sample data if empty
        if (hotelDataService.isEmpty()) {
            hotelController.loadSampleData();
        }
    }
    
    private MenuBar createMenuBar() {
        MenuBar menuBar = new MenuBar();
        
        // File menu
        Menu fileMenu = new Menu("File");
        MenuItem saveItem = new MenuItem("Save Data");
        saveItem.setOnAction(e -> hotelController.saveData());
        
        MenuItem loadItem = new MenuItem("Load Data");
        loadItem.setOnAction(e -> hotelController.loadData());
        
        MenuItem exitItem = new MenuItem("Exit");
        exitItem.setOnAction(e -> System.exit(0));
        
        fileMenu.getItems().addAll(saveItem, loadItem, new SeparatorMenuItem(), exitItem);
        
        // Edit menu
        Menu editMenu = new Menu("Edit");
        MenuItem clearDataItem = new MenuItem("Clear All Data");
        clearDataItem.setOnAction(e -> hotelController.clearAllData());
        
        MenuItem loadSampleItem = new MenuItem("Load Sample Data");
        loadSampleItem.setOnAction(e -> hotelController.loadSampleData());
        
        editMenu.getItems().addAll(clearDataItem, loadSampleItem);
        
        // Help menu
        Menu helpMenu = new Menu("Help");
        MenuItem aboutItem = new MenuItem("About");
        aboutItem.setOnAction(e -> showAboutDialog());
        
        helpMenu.getItems().add(aboutItem);
        
        menuBar.getMenus().addAll(fileMenu, editMenu, helpMenu);
        return menuBar;
    }
    
    private TabPane createMainTabPane() {
        TabPane tabPane = new TabPane();
        
        // Room Management Tab
        // Tab roomTab = new Tab("Room Management");
        // roomTab.setContent(hotelController.createRoomManagementView());
        // roomTab.setClosable(false);
        // tabPane.getTabs().add(roomTab);
        
        // Room Management Tab
        Tab roomTab = new Tab("Room Management");
        roomTab.setContent(hotelController.createRoomManagementView());
        roomTab.setClosable(false);
        tabPane.getTabs().add(roomTab);
        
        // Customer Management Tab
        Tab customerTab = new Tab("Customer Management");
        customerTab.setContent(hotelController.createCustomerManagementView());
        customerTab.setClosable(false);
        tabPane.getTabs().add(customerTab);
        
        // Booking Management Tab
        Tab bookingTab = new Tab("Booking Management");
        bookingTab.setContent(hotelController.createBookingManagementView());
        bookingTab.setClosable(false);
        tabPane.getTabs().add(bookingTab);
        
        // Billing Management Tab
        Tab billingTab = new Tab("Billing Management");
        billingTab.setContent(hotelController.createBillingManagementView());
        billingTab.setClosable(false);
        tabPane.getTabs().add(billingTab);
        
        // Reports Tab
        Tab reportsTab = new Tab("Reports");
        reportsTab.setContent(hotelController.createReportsView());
        reportsTab.setClosable(false);
        tabPane.getTabs().add(reportsTab);
        
        return tabPane;
    }
    
    private HBox createStatusBar() {
        HBox statusBar = new HBox(10);
        statusBar.setPadding(new Insets(5));
        statusBar.setAlignment(Pos.CENTER_LEFT);
        statusBar.setStyle("-fx-background-color: #f0f0f0; -fx-border-color: #ccc;");
        
        Label statusLabel = new Label("Ready");
        Label roomCountLabel = new Label();
        Label customerCountLabel = new Label();
        Label bookingCountLabel = new Label();
        
        // Update status labels periodically
        updateStatusBar(statusLabel, roomCountLabel, customerCountLabel, bookingCountLabel);
        
        statusBar.getChildren().addAll(statusLabel, new Separator(), roomCountLabel, 
                                     new Separator(), customerCountLabel, 
                                     new Separator(), bookingCountLabel);
        
        return statusBar;
    }
    
    private void updateStatusBar(Label status, Label rooms, Label customers, Label bookings) {
        var stats = hotelDataService.getStatistics();
        status.setText("Status: Ready");
        rooms.setText("Rooms: " + stats.get("totalRooms"));
        customers.setText("Customers: " + stats.get("totalCustomers"));
        bookings.setText("Bookings: " + stats.get("activeBookings"));
    }
    
    private void showAboutDialog() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About Hotel Management System");
        alert.setHeaderText("Hotel Management System v1.0");
        alert.setContentText("A comprehensive hotel management system demonstrating:\n" +
                          "JavaFX GUI with Scene Builder components\n" +
                          "Object-Oriented Programming concepts\n" +
                          "Generics and Collections Framework\n" +
                          "Multithreading and Synchronization\n" +
                          "File I/O and Serialization\n" +
                          "Billing and Reporting features");
        alert.showAndWait();
    }
    
    @Override
    public void stop() {
        // Save data on application close
        hotelController.saveData();
        hotelController.shutdown();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
