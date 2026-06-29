package Car_Booking;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

// JavaFX GUI for adding and viewing bookings.
public class GUI extends Application {

    @Override
    public void start(Stage primaryStage) {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setStyle("-fx-background-color: #e8f4fd; -fx-padding: 20;");

        Label title = new Label("Taxi Ride Booking System");
        title.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");
        GridPane.setColumnSpan(title, 2);
        grid.add(title, 0, 0);

        TextField pickupField  = addRow(grid, "Pickup Location:",   1);
        TextField dropoffField = addRow(grid, "Dropoff Location:",  2);
        TextField distField    = addRow(grid, "Distance (km):",     3);
        TextField dateField    = addRow(grid, "Date (DD/MM/YYYY):", 4);
        TextField driverField  = addRow(grid, "Driver ID:",         5);

        Button addBtn  = new Button("Add Booking");
        Button showBtn = new Button("Show Bookings");
        grid.add(addBtn,  0, 6);
        grid.add(showBtn, 1, 6);

        TextArea outputArea = new TextArea();
        outputArea.setPrefRowCount(8);
        outputArea.setWrapText(true);
        outputArea.setEditable(false);
        GridPane.setColumnSpan(outputArea, 2);
        grid.add(outputArea, 0, 7);

        addBtn.setOnAction(e -> {
            try {
                String pickup   = pickupField.getText().trim();
                String dropoff  = dropoffField.getText().trim();
                double distance = Double.parseDouble(distField.getText().trim());
                String date     = dateField.getText().trim();
                Driver driver   = Main.system.findDriverById(driverField.getText().trim());
                if (driver == null) {
                    outputArea.setText("Driver not found.");
                    return;
                }
                Booking booking = new Booking(pickup, dropoff, distance, date, new Passenger[0]);
                booking.setDriver(driver);
                booking.setFare(booking.getTotalFare());
                Main.system.addBooking(booking);
                outputArea.setText("Booking added!\n" + booking.toString());
                pickupField.clear();
                dropoffField.clear();
                distField.clear();
                dateField.clear();
                driverField.clear();
            } catch (Exception ex) {
                outputArea.setText("Error: " + ex.getMessage());
            }
        });

        showBtn.setOnAction(e -> {
            String result = "";
            for (Booking b : Main.system.getBookings()) {
                result += b.toString() + "\n------------------\n";
            }
            if (result.length() == 0) {
                outputArea.setText("No bookings found.");
            } else {
                outputArea.setText(result);
            }
        });

        Scene scene = new Scene(grid, 420, 520);
        primaryStage.setTitle("Taxi Ride Booking System");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private TextField addRow(GridPane grid, String labelText, int row) {
        grid.add(new Label(labelText), 0, row);
       TextField field = new TextField();
        grid.add(field, 1, row);
        return field;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
