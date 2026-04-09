package com.hotel.view;

import com.hotel.controller.HotelController;
import com.hotel.model.Customer;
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

/**
 * Customer Management View demonstrating JavaFX components
 */
public class CustomerManagementView {
    private final HotelController controller;
    private final HotelDataService hotelDataService;
    
    private TableView<Customer> customerTable;
    private TextField nameField;
    private TextField contactNumberField;
    private TextField emailField;
    private TextField addressField;
    private TextField searchField;
    
    public CustomerManagementView(HotelController controller, HotelDataService hotelDataService) {
        this.controller = controller;
        this.hotelDataService = hotelDataService;
    }
    
    public VBox createView() {
        VBox mainContainer = new VBox(10);
        mainContainer.setPadding(new Insets(20));
        
        // Title
        Label titleLabel = new Label("Customer Management");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        
        // Search section
        HBox searchSection = createSearchSection();
        
        // Form section
        GridPane formGrid = createCustomerForm();
        
        // Table section
        VBox tableSection = createCustomerTableSection();
        
        // Button section
        HBox buttonSection = createButtonSection();
        
        mainContainer.getChildren().addAll(titleLabel, searchSection, formGrid, 
                                          new Separator(), tableSection, buttonSection);
        
        return mainContainer;
    }
    
    private HBox createSearchSection() {
        HBox searchBox = new HBox(10);
        searchBox.setAlignment(Pos.CENTER_LEFT);
        searchBox.setPadding(new Insets(10));
        searchBox.setStyle("-fx-background-color: #f0f0f0; -fx-border-color: #ddd; -fx-border-radius: 5;");
        
        Label searchLabel = new Label("Search Customer:");
        searchField = new TextField();
        searchField.setPromptText("Enter customer name to search");
        searchField.setPrefWidth(300);
        
        Button searchButton = new Button("Search");
        searchButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
        searchButton.setOnAction(e -> searchCustomers());
        
        Button clearSearchButton = new Button("Clear");
        clearSearchButton.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white;");
        clearSearchButton.setOnAction(e -> clearSearch());
        
        searchBox.getChildren().addAll(searchLabel, searchField, searchButton, clearSearchButton);
        
        return searchBox;
    }
    
    private GridPane createCustomerForm() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.setStyle("-fx-background-color: #f9f9f9; -fx-border-color: #ddd; -fx-border-radius: 5;");
        
        // Form fields
        Label nameLabel = new Label("Name:");
        nameField = new TextField();
        nameField.setPromptText("Enter customer name");
        
        Label contactNumberLabel = new Label("Contact Number:");
        contactNumberField = new TextField();
        contactNumberField.setPromptText("Enter contact number");
        
        Label emailLabel = new Label("Email:");
        emailField = new TextField();
        emailField.setPromptText("Enter email address");
        
        Label addressLabel = new Label("Address:");
        addressField = new TextField();
        addressField.setPromptText("Enter address");
        
        // Add to grid
        grid.add(nameLabel, 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(contactNumberLabel, 0, 1);
        grid.add(contactNumberField, 1, 1);
        grid.add(emailLabel, 0, 2);
        grid.add(emailField, 1, 2);
        grid.add(addressLabel, 0, 3);
        grid.add(addressField, 1, 3);
        
        return grid;
    }
    
    private VBox createCustomerTableSection() {
        VBox tableContainer = new VBox(10);
        
        // Table title
        Label tableTitle = new Label("Customer List");
        tableTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        // Create table
        customerTable = createCustomerTable();
        
        tableContainer.getChildren().addAll(tableTitle, customerTable);
        
        return tableContainer;
    }
    
    private TableView<Customer> createCustomerTable() {
        TableView<Customer> table = new TableView<>();
        
        // Columns
        TableColumn<Customer, String> idCol = new TableColumn<>("Customer ID");
        idCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getId()));
        
        TableColumn<Customer, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getName()));
        
        TableColumn<Customer, String> contactCol = new TableColumn<>("Contact");
        contactCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getContactNumber()));
        
        TableColumn<Customer, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getEmail()));
        
        TableColumn<Customer, String> addressCol = new TableColumn<>("Address");
        addressCol.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getAddress()));
        
        TableColumn<Customer, Integer> loyaltyCol = new TableColumn<>("Loyalty Points");
        loyaltyCol.setCellValueFactory(cellData -> 
            new SimpleObjectProperty<>(cellData.getValue().getLoyaltyPoints()));
        
        table.getColumns().addAll(idCol, nameCol, contactCol, emailCol, addressCol, loyaltyCol);
        
        // Set table properties
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(300);
        
        // Load data - defer to avoid initialization issues
        Platform.runLater(this::refreshCustomerTable);
        
        return table;
    }
    
    private HBox createButtonSection() {
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        
        Button addButton = new Button("Add Customer");
        addButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        addButton.setOnAction(e -> addCustomer());
        
        Button clearButton = new Button("Clear Form");
        clearButton.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white;");
        clearButton.setOnAction(e -> clearForm());
        
        Button refreshButton = new Button("Refresh");
        refreshButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
        refreshButton.setOnAction(e -> refreshCustomerTable());
        
        buttonBox.getChildren().addAll(addButton, clearButton, refreshButton);
        
        return buttonBox;
    }
    
    private void addCustomer() {
        String name = nameField.getText().trim();
        String contactNumber = contactNumberField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressField.getText().trim();
        
        if (name.isEmpty() || contactNumber.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", 
                     "Please fill in name and contact number.");
            return;
        }
        
        controller.addCustomer(name, contactNumber, email, address);
        clearForm();
    }
    
    private void clearForm() {
        nameField.clear();
        contactNumberField.clear();
        emailField.clear();
        addressField.clear();
    }
    
    private void searchCustomers() {
        String searchText = searchField.getText().trim();
        if (searchText.isEmpty()) {
            refreshCustomerTable();
            return;
        }
        
        ObservableList<Customer> filteredCustomers = FXCollections.observableArrayList(
            hotelDataService.searchCustomersByName(searchText));
        customerTable.setItems(filteredCustomers);
    }
    
    private void clearSearch() {
        searchField.clear();
        refreshCustomerTable();
    }
    
    public void refreshCustomerTable() {
        ObservableList<Customer> customers = FXCollections.observableArrayList(
            hotelDataService.getAllCustomers());
        customerTable.setItems(customers);
    }
    
    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
