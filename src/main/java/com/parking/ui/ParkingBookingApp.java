package com.parking.ui;

import com.parking.model.ParkingSlot;
import com.parking.model.User;
import com.parking.model.Booking;
import com.parking.service.ParkingSlotService;
import com.parking.service.UserService;
import com.parking.service.BookingService;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ParkingBookingApp extends Application {
    
    private User currentUser;
    private ParkingSlotService slotService;
    private UserService userService;
    private BookingService bookingService;
    
    @Override
    public void start(Stage primaryStage) {
        slotService = new ParkingSlotService();
        userService = new UserService();
        bookingService = new BookingService();
        
        primaryStage.setTitle("Smart Parking Slot Booking System");
        
        // Create main layout
        BorderPane mainLayout = new BorderPane();
        
        // Create login screen first
        Scene loginScene = createLoginScene(primaryStage);
        primaryStage.setScene(loginScene);
        primaryStage.setWidth(800);
        primaryStage.setHeight(600);
        primaryStage.show();
    }
    
    private Scene createLoginScene(Stage primaryStage) {
        VBox loginLayout = new VBox(20);
        loginLayout.setAlignment(Pos.CENTER);
        loginLayout.setPadding(new Insets(50));
        
        Label titleLabel = new Label("Smart Parking Booking System");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        
        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setPrefWidth(200);
        
        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        emailField.setPrefWidth(200);
        
        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone Number");
        phoneField.setPrefWidth(200);
        
        TextField vehicleField = new TextField();
        vehicleField.setPromptText("Vehicle Number");
        vehicleField.setPrefWidth(200);
        
        Button loginButton = new Button("Login / Register");
        loginButton.setPrefWidth(200);
        loginButton.setOnAction(e -> {
            String username = usernameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String vehicle = vehicleField.getText().trim();
            
            if (username.isEmpty() || email.isEmpty() || phone.isEmpty() || vehicle.isEmpty()) {
                showAlert("Please fill in all fields!");
                return;
            }
            
            // Try to get existing user or create new one
            currentUser = userService.getUserByUsername(username);
            if (currentUser == null) {
                currentUser = new User(username, email, phone, vehicle);
                if (userService.createUser(currentUser)) {
                    showAlert("New user created successfully!");
                } else {
                    showAlert("Failed to create user!");
                    return;
                }
            }
            
            // Switch to main application
            Scene mainScene = createMainScene(primaryStage);
            primaryStage.setScene(mainScene);
        });
        
        loginLayout.getChildren().addAll(titleLabel, usernameField, emailField, phoneField, vehicleField, loginButton);
        
        return new Scene(loginLayout);
    }
    
    private Scene createMainScene(Stage primaryStage) {
        BorderPane mainLayout = new BorderPane();
        
        // Top menu
        HBox menuBar = new HBox(10);
        menuBar.setPadding(new Insets(10));
        menuBar.setStyle("-fx-background-color: #f0f0f0;");
        
        Button viewSlotsButton = new Button("Available Slots");
        Button myBookingsButton = new Button("My Bookings");
        Button logoutButton = new Button("Logout");
        
        viewSlotsButton.setOnAction(e -> showAvailableSlots(mainLayout));
        myBookingsButton.setOnAction(e -> showMyBookings(mainLayout));
        logoutButton.setOnAction(e -> {
            currentUser = null;
            Scene loginScene = createLoginScene(primaryStage);
            primaryStage.setScene(loginScene);
        });
        
        menuBar.getChildren().addAll(viewSlotsButton, myBookingsButton, logoutButton);
        mainLayout.setTop(menuBar);
        
        // Center content
        showAvailableSlots(mainLayout);
        
        return new Scene(mainLayout);
    }
    
    private void showAvailableSlots(BorderPane mainLayout) {
        VBox slotsLayout = new VBox(20);
        slotsLayout.setPadding(new Insets(20));
        
        Label titleLabel = new Label("Available Parking Slots");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        // Create table for slots
        TableView<ParkingSlot> slotsTable = new TableView<>();
        
        TableColumn<ParkingSlot, String> slotNumberCol = new TableColumn<>("Slot Number");
        slotNumberCol.setCellValueFactory(new PropertyValueFactory<>("slotNumber"));
        
        TableColumn<ParkingSlot, String> locationCol = new TableColumn<>("Location");
        locationCol.setCellValueFactory(new PropertyValueFactory<>("location"));
        
        TableColumn<ParkingSlot, Double> rateCol = new TableColumn<>("Hourly Rate");
        rateCol.setCellValueFactory(new PropertyValueFactory<>("hourlyRate"));
        
        TableColumn<ParkingSlot, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("slotType"));
        
        TableColumn<ParkingSlot, Void> actionCol = new TableColumn<>("Action");
        actionCol.setCellFactory(param -> new TableCell<ParkingSlot, Void>() {
            private final Button bookButton = new Button("Book");
            
            {
                bookButton.setOnAction(event -> {
                    ParkingSlot slot = getTableView().getItems().get(getIndex());
                    showBookingDialog(slot);
                });
            }
            
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(bookButton);
                }
            }
        });
        
        slotsTable.getColumns().addAll(slotNumberCol, locationCol, rateCol, typeCol, actionCol);
        
        // Load available slots
        List<ParkingSlot> availableSlots = slotService.getAllAvailableSlots();
        ObservableList<ParkingSlot> slotsData = FXCollections.observableArrayList(availableSlots);
        slotsTable.setItems(slotsData);
        
        slotsLayout.getChildren().addAll(titleLabel, slotsTable);
        mainLayout.setCenter(slotsLayout);
    }
    
    private void showMyBookings(BorderPane mainLayout) {
        VBox bookingsLayout = new VBox(20);
        bookingsLayout.setPadding(new Insets(20));
        
        Label titleLabel = new Label("My Bookings");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        // Create table for bookings
        TableView<Booking> bookingsTable = new TableView<>();
        
        TableColumn<Booking, Integer> bookingIdCol = new TableColumn<>("Booking ID");
        bookingIdCol.setCellValueFactory(new PropertyValueFactory<>("bookingId"));
        
        TableColumn<Booking, String> startTimeCol = new TableColumn<>("Start Time");
        startTimeCol.setCellValueFactory(new PropertyValueFactory<>("startTime"));
        
        TableColumn<Booking, String> endTimeCol = new TableColumn<>("End Time");
        endTimeCol.setCellValueFactory(new PropertyValueFactory<>("endTime"));
        
        TableColumn<Booking, Double> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(new PropertyValueFactory<>("totalAmount"));
        
        TableColumn<Booking, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        
        TableColumn<Booking, Void> actionCol = new TableColumn<>("Action");
        actionCol.setCellFactory(param -> new TableCell<Booking, Void>() {
            private final Button cancelButton = new Button("Cancel");
            
            {
                cancelButton.setOnAction(event -> {
                    Booking booking = getTableView().getItems().get(getIndex());
                    if ("Active".equals(booking.getStatus())) {
                        if (bookingService.cancelBooking(booking.getBookingId())) {
                            showAlert("Booking cancelled successfully!");
                            showMyBookings(mainLayout); // Refresh the view
                        } else {
                            showAlert("Failed to cancel booking!");
                        }
                    } else {
                        showAlert("Cannot cancel this booking!");
                    }
                });
            }
            
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    Booking booking = getTableView().getItems().get(getIndex());
                    if ("Active".equals(booking.getStatus())) {
                        setGraphic(cancelButton);
                    } else {
                        setGraphic(null);
                    }
                }
            }
        });
        
        bookingsTable.getColumns().addAll(bookingIdCol, startTimeCol, endTimeCol, amountCol, statusCol, actionCol);
        
        // Load user bookings
        List<Booking> userBookings = bookingService.getUserBookings(currentUser.getUserId());
        ObservableList<Booking> bookingsData = FXCollections.observableArrayList(userBookings);
        bookingsTable.setItems(bookingsData);
        
        bookingsLayout.getChildren().addAll(titleLabel, bookingsTable);
        mainLayout.setCenter(bookingsLayout);
    }
    
    private void showBookingDialog(ParkingSlot slot) {
        Stage dialogStage = new Stage();
        dialogStage.setTitle("Book Parking Slot: " + slot.getSlotNumber());
        
        VBox dialogLayout = new VBox(20);
        dialogLayout.setPadding(new Insets(20));
        
        Label slotInfoLabel = new Label("Slot: " + slot.getSlotNumber() + " | Location: " + slot.getLocation() + " | Rate: ₹" + slot.getHourlyRate() + "/hour");
        
        Label startTimeLabel = new Label("Start Time:");
        TextField startTimeField = new TextField();
        startTimeField.setText(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
        
        Label endTimeLabel = new Label("End Time:");
        TextField endTimeField = new TextField();
        endTimeField.setText(LocalDateTime.now().plusHours(2).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
        
        Label durationLabel = new Label("Duration (hours):");
        TextField durationField = new TextField();
        durationField.setText("2");
        durationField.setOnKeyReleased(e -> {
            try {
                double hours = Double.parseDouble(durationField.getText());
                LocalDateTime start = LocalDateTime.parse(startTimeField.getText(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
                LocalDateTime end = start.plusHours((long) hours);
                endTimeField.setText(end.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
            } catch (Exception ex) {
                // Invalid input, ignore
            }
        });
        
        Label totalLabel = new Label("Total Amount: ₹" + (slot.getHourlyRate() * 2));
        
        HBox buttonLayout = new HBox(10);
        Button bookButton = new Button("Confirm Booking");
        Button cancelButton = new Button("Cancel");
        
        bookButton.setOnAction(e -> {
            try {
                LocalDateTime startTime = LocalDateTime.parse(startTimeField.getText(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
                LocalDateTime endTime = LocalDateTime.parse(endTimeField.getText(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
                double hours = Double.parseDouble(durationField.getText());
                double totalAmount = slot.getHourlyRate() * hours;
                
                Booking booking = new Booking(currentUser.getUserId(), slot.getSlotId(), startTime, endTime, totalAmount);
                
                if (bookingService.createBooking(booking)) {
                    showAlert("Booking created successfully! Booking ID: " + booking.getBookingId());
                    dialogStage.close();
                } else {
                    showAlert("Failed to create booking!");
                }
            } catch (Exception ex) {
                showAlert("Invalid date/time format!");
            }
        });
        
        cancelButton.setOnAction(e -> dialogStage.close());
        
        buttonLayout.getChildren().addAll(bookButton, cancelButton);
        dialogLayout.getChildren().addAll(slotInfoLabel, startTimeLabel, startTimeField, durationLabel, durationField, 
                                        endTimeLabel, endTimeField, totalLabel, buttonLayout);
        
        Scene dialogScene = new Scene(dialogLayout);
        dialogStage.setScene(dialogScene);
        dialogStage.show();
    }
    
    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
