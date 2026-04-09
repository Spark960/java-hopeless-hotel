package com.hotel.view;

import com.hotel.controller.HotelController;
import com.hotel.model.Room;
import com.hotel.model.RoomType;
import com.hotel.service.HotelDataService;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.chart.*;
import javafx.scene.chart.PieChart.Data;
import javafx.application.Platform;
import javafx.stage.Stage;
import javafx.scene.Scene;

import java.text.DecimalFormat;
import java.util.Map;

/**
 * Reports View demonstrating JavaFX components and reporting features
 */
public class ReportsView {
    private final HotelController controller;
    private final HotelDataService hotelDataService;
    
    public ReportsView(HotelController controller, HotelDataService hotelDataService) {
        this.controller = controller;
        this.hotelDataService = hotelDataService;
    }
    
    public VBox createView() {
        VBox mainContainer = new VBox(10);
        mainContainer.setPadding(new Insets(20));
        
        // Title
        Label titleLabel = new Label("Reports & Analytics");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        
        // Report buttons section
        HBox reportButtonsSection = createReportButtonsSection();
        
        // Charts section
        VBox chartsSection = createChartsSection();
        
        // Summary section
        VBox summarySection = createSummarySection();
        
        mainContainer.getChildren().addAll(titleLabel, reportButtonsSection, 
                                          new Separator(), chartsSection, 
                                          new Separator(), summarySection);
        
        return mainContainer;
    }
    
    private HBox createReportButtonsSection() {
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(20));
        buttonBox.setStyle("-fx-background-color: #f5f5f5; -fx-border-color: #ddd; -fx-border-radius: 5;");
        
        Button occupancyReportButton = new Button("Occupancy Report");
        occupancyReportButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        occupancyReportButton.setOnAction(e -> generateOccupancyReport());
        
        Button revenueReportButton = new Button("Revenue Report");
        revenueReportButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
        revenueReportButton.setOnAction(e -> generateRevenueReport());
        
        Button customerReportButton = new Button("Customer Report");
        customerReportButton.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white;");
        customerReportButton.setOnAction(e -> generateCustomerReport());
        
        Button roomReportButton = new Button("Room Analysis");
        roomReportButton.setStyle("-fx-background-color: #9C27B0; -fx-text-fill: white;");
        roomReportButton.setOnAction(e -> generateRoomAnalysis());
        
        buttonBox.getChildren().addAll(occupancyReportButton, revenueReportButton, 
                                    customerReportButton, roomReportButton);
        
        return buttonBox;
    }
    
    private VBox createChartsSection() {
        VBox chartsContainer = new VBox(20);
        chartsContainer.setPadding(new Insets(20));
        
        Label chartsTitle = new Label("Visual Analytics");
        chartsTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        HBox chartsBox = new HBox(20);
        chartsBox.setAlignment(Pos.CENTER);
        
        // Pie chart for room types
        VBox pieChartBox = createPieChartBox();
        
        // Bar chart for revenue
        VBox barChartBox = createBarChartBox();
        
        chartsBox.getChildren().addAll(pieChartBox, barChartBox);
        
        chartsContainer.getChildren().addAll(chartsTitle, chartsBox);
        
        return chartsContainer;
    }
    
    private VBox createPieChartBox() {
        VBox box = new VBox(10);
        box.setAlignment(Pos.CENTER);
        
        Label pieChartLabel = new Label("Room Distribution");
        pieChartLabel.setStyle("-fx-font-weight: bold;");
        
        PieChart pieChart = createRoomTypePieChart();
        
        box.getChildren().addAll(pieChartLabel, pieChart);
        return box;
    }
    
    private VBox createBarChartBox() {
        VBox box = new VBox(10);
        box.setAlignment(Pos.CENTER);
        
        Label barChartLabel = new Label("Revenue by Room Type");
        barChartLabel.setStyle("-fx-font-weight: bold;");
        
        BarChart<String, Number> barChart = createRevenueBarChart();
        
        box.getChildren().addAll(barChartLabel, barChart);
        return box;
    }
    
    private PieChart createRoomTypePieChart() {
        Map<RoomType, Long> roomCountByType = hotelDataService.getRoomCountByType();
        
        ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList();
        
        for (Map.Entry<RoomType, Long> entry : roomCountByType.entrySet()) {
            pieChartData.add(new PieChart.Data(
                entry.getKey().getDisplayName() + " (" + entry.getValue() + ")", 
                entry.getValue()));
        }
        
        PieChart pieChart = new PieChart(pieChartData);
        pieChart.setTitle("Room Types Distribution");
        pieChart.setPrefSize(300, 250);
        
        return pieChart;
    }
    
    private BarChart<String, Number> createRevenueBarChart() {
        Map<String, Double> revenueByRoomType = hotelDataService.getTotalRevenueByRoomType();
        
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Room Type");
        
        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Revenue ($)");
        
        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Revenue by Room Type");
        barChart.setPrefSize(400, 250);
        
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Total Revenue");
        
        for (Map.Entry<String, Double> entry : revenueByRoomType.entrySet()) {
            series.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
        }
        
        barChart.getData().add(series);
        
        return barChart;
    }
    
    private VBox createSummarySection() {
        VBox summaryContainer = new VBox(10);
        summaryContainer.setPadding(new Insets(20));
        summaryContainer.setStyle("-fx-background-color: #f0f8ff; -fx-border-color: #4682b4; -fx-border-radius: 5;");
        
        Label summaryTitle = new Label("Summary Statistics");
        summaryTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #4682b4;");
        
        TextArea summaryArea = new TextArea();
        summaryArea.setEditable(false);
        summaryArea.setWrapText(true);
        summaryArea.setPrefHeight(200);
        summaryArea.setText(generateSummaryText());
        
        summaryContainer.getChildren().addAll(summaryTitle, summaryArea);
        
        return summaryContainer;
    }
    
    private String generateSummaryText() {
        var stats = hotelDataService.getStatistics();
        DecimalFormat df = new DecimalFormat("#,##0.00");
        
        StringBuilder summary = new StringBuilder();
        summary.append("HOTEL OPERATIONS SUMMARY\n");
        summary.append("========================\n\n");
        
        summary.append("Room Statistics:\n");
        summary.append("- Total Rooms: ").append(stats.get("totalRooms")).append("\n");
        summary.append("- Available Rooms: ").append(stats.get("availableRooms")).append("\n");
        summary.append("- Occupied Rooms: ").append(stats.get("totalRooms")).append(" - ")
               .append(stats.get("availableRooms")).append(" = ")
               .append((Integer)stats.get("totalRooms") - (Integer)stats.get("availableRooms")).append("\n\n");
        
        summary.append("Customer Statistics:\n");
        summary.append("- Total Customers: ").append(stats.get("totalCustomers")).append("\n\n");
        
        summary.append("Booking Statistics:\n");
        summary.append("- Active Bookings: ").append(stats.get("activeBookings")).append("\n");
        summary.append("- Total Revenue: $").append(df.format(stats.get("totalRevenue"))).append("\n");
        
        if ((Integer)stats.get("activeBookings") > 0) {
            Double averageRevenue = (Double)stats.get("totalRevenue") / (Integer)stats.get("activeBookings");
            summary.append("- Average Revenue per Booking: $").append(df.format(averageRevenue)).append("\n");
        }
        
        return summary.toString();
    }
    
    private void generateOccupancyReport() {
        StringBuilder report = new StringBuilder();
        report.append("OCCUPANCY REPORT\n");
        report.append("================\n\n");
        
        var stats = hotelDataService.getStatistics();
        Integer totalRooms = (Integer) stats.get("totalRooms");
        Integer availableRooms = (Integer) stats.get("availableRooms");
        Integer occupiedRooms = totalRooms - availableRooms;
        
        double occupancyRate = totalRooms > 0 ? (double) occupiedRooms / totalRooms * 100 : 0;
        
        report.append("Total Rooms: ").append(totalRooms).append("\n");
        report.append("Occupied Rooms: ").append(occupiedRooms).append("\n");
        report.append("Available Rooms: ").append(availableRooms).append("\n");
        report.append("Occupancy Rate: ").append(String.format("%.1f%%", occupancyRate)).append("\n\n");
        
        report.append("ROOM DETAILS:\n");
        report.append("-------------\n");
        
        for (Room room : hotelDataService.getAllRooms()) {
            report.append("Room ").append(room.getRoomNumber())
                   .append(" [").append(room.getRoomType().getDisplayName()).append("] - ")
                   .append(room.getIsAvailable() ? "Available" : "Occupied").append("\n");
        }
        
        showReportDialog("Occupancy Report", report.toString());
    }
    
    private void generateRevenueReport() {
        StringBuilder report = new StringBuilder();
        report.append("REVENUE REPORT\n");
        report.append("==============\n\n");
        
        var stats = hotelDataService.getStatistics();
        DecimalFormat df = new DecimalFormat("#,##0.00");
        
        report.append("Total Revenue: $").append(df.format(stats.get("totalRevenue"))).append("\n");
        report.append("Active Bookings: ").append(stats.get("activeBookings")).append("\n\n");
        
        report.append("REVENUE BY ROOM TYPE:\n");
        report.append("---------------------\n");
        
        Map<String, Double> revenueByRoomType = hotelDataService.getTotalRevenueByRoomType();
        for (Map.Entry<String, Double> entry : revenueByRoomType.entrySet()) {
            report.append(entry.getKey()).append(": $").append(df.format(entry.getValue())).append("\n");
        }
        
        report.append("\nBOOKING DETAILS:\n");
        report.append("---------------\n");
        
        for (var booking : hotelDataService.getActiveBookings()) {
            report.append("ID: ").append(booking.getBookingId()).append("\n");
            report.append("Customer: ").append(booking.getCustomer().getName()).append("\n");
            report.append("Room: ").append(booking.getRoom().getRoomNumber()).append("\n");
            report.append("Amount: $").append(df.format(booking.getTotalAmount())).append("\n");
            report.append("Days: ").append(booking.getNumberOfDays()).append("\n");
            report.append("-------------------\n");
        }
        
        showReportDialog("Revenue Report", report.toString());
    }
    
    private void generateCustomerReport() {
        StringBuilder report = new StringBuilder();
        report.append("CUSTOMER REPORT\n");
        report.append("===============\n\n");
        
        report.append("Total Customers: ").append(hotelDataService.getAllCustomers().size()).append("\n\n");
        
        report.append("CUSTOMER DETAILS:\n");
        report.append("----------------\n");
        
        for (var customer : hotelDataService.getAllCustomers()) {
            report.append("ID: ").append(customer.getId()).append("\n");
            report.append("Name: ").append(customer.getName()).append("\n");
            report.append("Contact: ").append(customer.getContactNumber()).append("\n");
            report.append("Email: ").append(customer.getEmail()).append("\n");
            report.append("Loyalty Points: ").append(customer.getLoyaltyPoints()).append("\n");
            report.append("Premium Customer: ").append(customer.isPremiumCustomer() ? "Yes" : "No").append("\n");
            report.append("-------------------\n");
        }
        
        showReportDialog("Customer Report", report.toString());
    }
    
    private void generateRoomAnalysis() {
        StringBuilder report = new StringBuilder();
        report.append("ROOM ANALYSIS REPORT\n");
        report.append("====================\n\n");
        
        report.append("ROOM TYPE DISTRIBUTION:\n");
        report.append("----------------------\n");
        
        Map<RoomType, Long> roomCountByType = hotelDataService.getRoomCountByType();
        for (Map.Entry<RoomType, Long> entry : roomCountByType.entrySet()) {
            report.append(entry.getKey().getDisplayName()).append(": ").append(entry.getValue()).append(" rooms\n");
        }
        
        report.append("\nROOM DETAILS:\n");
        report.append("-------------\n");
        
        for (Room room : hotelDataService.getAllRooms()) {
            report.append("Room ").append(room.getRoomNumber()).append("\n");
            report.append("Type: ").append(room.getRoomType().getDisplayName()).append("\n");
            report.append("Price: $").append(room.getPricePerDay()).append("/night\n");
            report.append("Status: ").append(room.getIsAvailable() ? "Available" : "Occupied").append("\n");
            report.append("Description: ").append(room.getDescription()).append("\n");
            report.append("-------------------\n");
        }
        
        showReportDialog("Room Analysis Report", report.toString());
    }
    
    private void showReportDialog(String title, String content) {
        TextArea reportArea = new TextArea(content);
        reportArea.setEditable(false);
        reportArea.setWrapText(true);
        reportArea.setPrefHeight(400);
        
        ScrollPane scrollPane = new ScrollPane(reportArea);
        
        Stage reportStage = new Stage();
        reportStage.setTitle(title);
        reportStage.setScene(new Scene(scrollPane, 600, 500));
        reportStage.show();
    }
    
    public void refreshReports() {
        // Refresh summary text when data changes
        // This would be called when the reports tab is activated
    }
}
