package Car_Booking;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Formatter;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

// Entry point & menu controller for the Taxi Ride Booking System.
public class Main {

    public static RideBookingSystem system = new RideBookingSystem();
    public static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        fillList();
        System.out.println("**** Welcome To Taxi Ride Booking System ****");
        int choice = 0;
        do {
            try {
                menu();
                choice = Integer.parseInt(input.nextLine().trim());
                switch (choice) {
                    case 1:
                        addVehicle();
                        break;
                    case 2:
                        displayAllVehicles();
                        break;
                    case 3:
                        showVehicleDetails();
                        break;
                    case 4:
                        addDriver();
                        break;
                    case 5:
                        displayAllDrivers();
                        break;
                    case 6:
                        bookRide();
                        break;
                    case 7:
                        displayAllBookings();
                        break;
                    case 8:
                        searchBooking();
                        break;
                    case 9:
                        displayPassengers();
                        break;
                    case 10:
                        removePassenger();
                        break;
                    case 11:
                        searchPassengerInBooking();
                        break;
                    case 12:
                        checkLuxuryDiscount();
                        break;
                    case 13:
                        saveToFile();
                        break;
                    case 14:
                        readFromFile();
                        break;
                    case 15:
                        GUI.main(null);
                        break;
                    case 16:
                        System.out.println("Thank you!");
                        break;
                    default:
                        System.out.println("Invalid option!");
                }
            } catch (InputMismatchException ex) {
                System.err.println("Invalid input");
                input.nextLine();
            } catch (NullPointerException ex) {
                System.err.println(ex);
            } catch (ClassCastException ex) {
                System.err.println(ex);
            } catch (ArrayIndexOutOfBoundsException ex) {
                System.err.println(ex);
            } catch (Exception ex) {
                System.err.println(ex);
            }
        } while (choice != 16);
    }

    // print the main menu.
    public static void menu() {
        System.out.print(
                "\n1.  Add Vehicle.\n"
                + "2.  Display All Vehicles.\n"
                + "3.  Show Vehicle Details.\n"
                + "4.  Add Driver.\n"
                + "5.  Display All Drivers.\n"
                + "6.  Book a Ride.\n"
                + "7.  Display All Bookings.\n"
                + "8.  Search Booking by ID.\n"
                + "9.  Display Passengers in Booking.\n"
                + "10. Remove Passenger from Booking.\n"
                + "11. Search Passenger in Booking.\n"
                + "12. Check Luxury Car Discount.\n"
                + "13. Save Bookings to File.\n"
                + "14. Load Bookings from File.\n"
                + "15. Open GUI.\n"
                + "16. Exit.\n"
                + ">> ");
    }

    //fills the system with sample data.
    private static void fillList() {
        Taxi t1 = new Taxi("V-001", "Toyota", "Camry", "ABC123", true, "Standard", 3.5);
        Car c1 = new Car("V-002", "Honda", "Civic", "XYZ456", true, "Economy", 2.0);
        LuxuryCar lc1 = new LuxuryCar("V-003", "BMW", "7 Series", "LUX789", true, 4, 8.5);
        LuxuryCar lc2 = new LuxuryCar("V-004", "Mercedes", "S Class", "MRC001", true, 2, 7.0);
        ElectricCar ec1 = new ElectricCar("V-005", "Tesla", "Model 3", "ELC001", true, "Sedan", 2.5, 350.0, 1.5);
        system.addVehicle(t1);
        system.addVehicle(c1);
        system.addVehicle(lc1);
        system.addVehicle(lc2);
        system.addVehicle(ec1);

        Driver d1 = new Driver("D-001", "Ahmed Ali", "0501234567", 4.8, t1);
        Driver d2 = new Driver("D-002", "Sara Mohammed", "0559876543", 4.5, c1);
        Driver d3 = new Driver("D-003", "Khalid Hassan", "0531112222", 4.9, lc1);
        Driver d4 = new Driver("D-004", "Noura Salem", "0543334444", 4.7, ec1);
        system.addDriver(d1);
        system.addDriver(d2);
        system.addDriver(d3);
        system.addDriver(d4);

        Passenger p1 = new Passenger("P-001", "Lamar Saud", "0501111111", "lamar@email.com");
        Passenger p2 = new Passenger("P-002", "Omar Khalid", "0502222222", "omar@email.com");
        Passenger p3 = new Passenger("P-003", "Huda Fahad", "0503333333", "huda@email.com");

        Booking b1 = new Booking("Riyadh Airport", "King Fahd Road", 15.0, "01/05/2026",
                new Passenger[]{p1});
        b1.setDriver(d1);
        b1.setFare(b1.getTotalFare());
        b1.setStatus("Confirmed");
        system.addBooking(b1);

        Booking b2 = new Booking("KFUPM", "Mall of Dhahran", 8.0, "02/05/2026",
                new Passenger[]{p2, p3});
        b2.setDriver(d2);
        b2.setFare(b2.getTotalFare());
        b2.setStatus("Confirmed");
        system.addBooking(b2);
    }

    // --vehicle options 
    private static void addVehicle() {
        System.out.print("Select type (1=Taxi 2=Car 3=LuxuryCar 4=ElectricCar): ");
        int type = Integer.parseInt(input.nextLine().trim());

        System.out.print("Vehicle ID: ");
        String id = input.nextLine().trim();
        System.out.print("Brand: ");
        String brand = input.nextLine().trim();
        System.out.print("Model: ");
        String model = input.nextLine().trim();
        System.out.print("License Plate: ");
        String plate = input.nextLine().trim();
        System.out.print("Available (true/false): ");
        boolean avail = Boolean.parseBoolean(input.nextLine().trim());

        if (type == 1) {
            System.out.print("Taxi Type (e.g. Standard): ");
            String taxiType = input.nextLine().trim();
            System.out.print("Base Fare (SAR): ");
            double baseFare = Double.parseDouble(input.nextLine().trim());
            system.addVehicle(new Taxi(id, brand, model, plate, avail, taxiType, baseFare));

        } else if (type == 2) {
            System.out.print("Car Category (e.g. Economy): ");
            String cat = input.nextLine().trim();
            System.out.print("Price/km (SAR): ");
            double ppk = Double.parseDouble(input.nextLine().trim());
            system.addVehicle(new Car(id, brand, model, plate, avail, cat, ppk));

        } else if (type == 3) {
            System.out.print("Luxury Level (1-5): ");
            int lvl = Integer.parseInt(input.nextLine().trim());
            System.out.print("Premium Rate/km (SAR): ");
            double pr = Double.parseDouble(input.nextLine().trim());
            system.addVehicle(new LuxuryCar(id, brand, model, plate, avail, lvl, pr));

        } else if (type == 4) {
            System.out.print("Car Category: ");
            String eCat = input.nextLine().trim();
            System.out.print("Price/km (SAR): ");
            double ePpk = Double.parseDouble(input.nextLine().trim());
            System.out.print("Battery Range (km): ");
            double range = Double.parseDouble(input.nextLine().trim());
            System.out.print("Charging Rate (SAR): ");
            double cRate = Double.parseDouble(input.nextLine().trim());
            system.addVehicle(new ElectricCar(id, brand, model, plate, avail, eCat, ePpk, range, cRate));

        } else {
            System.out.println("Invalid vehicle type");
            return;
        }
        System.out.println("Vehicle added.Total vehicles: " + Vehicle.getTotalVehicles());
    }

    private static void displayAllVehicles() {
        system.displayAllVehicles();
    }

    private static void showVehicleDetails() {
        System.out.print("Vehicle ID: ");
        String id = input.nextLine().trim();
        Vehicle v = system.findVehicleById(id);
        if (v == null) {
            System.out.println("Vehicle not found.");
            return;
        }
        v.showDetails();
    }

    //driver options 
    private static void addDriver() {
        System.out.print("Driver ID: ");
        String dId = input.nextLine().trim();
        System.out.print("Full Name: ");
        String name = input.nextLine().trim();
        System.out.print("Phone: ");
        String phone = input.nextLine().trim();
        System.out.print("Rating (0.1 - 5.0): ");
        double rating = Double.parseDouble(input.nextLine().trim());
        system.displayAllVehicles();
        System.out.print("Assign Vehicle ID: ");
        Vehicle vehicle = system.findVehicleById(input.nextLine().trim());
        if (vehicle == null) {
            System.out.println("Vehicle not found — driver added without vehicle.");
        }

        //handels invalid variables and show error message.
        try {
            system.addDriver(new Driver(dId, name, phone, rating, vehicle));
            System.out.println("Driver added successfully.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private static void displayAllDrivers() {
        system.displayAllDrivers();
    }

    //booking options 
    private static void bookRide() {
        system.displayAllDrivers();
        System.out.print("Driver ID: ");
        Driver driver = system.findDriverById(input.nextLine().trim());
        if (driver == null) {
            System.out.println("Driver not found.");
            return;
        }

        System.out.print("Pickup Location: ");
        String pickup = input.nextLine().trim();
        System.out.print("Dropoff Location: ");
        String dropoff = input.nextLine().trim();
        System.out.print("Distance (km): ");
        double distance = Double.parseDouble(input.nextLine().trim());
        System.out.print("Booking Date (DD/MM/YYYY): ");
        String date = input.nextLine().trim();

        Booking booking = new Booking(pickup, dropoff, distance, date, new Passenger[0]);
        booking.setDriver(driver);
        booking.setFare(booking.getTotalFare());

        System.out.print("Number of Passengers (max " + Identifiable.MAX_PASSENGERS + "): ");
        int num = Integer.parseInt(input.nextLine().trim());
        if (num > Identifiable.MAX_PASSENGERS) {
            System.out.println("Max Passengers Limit at " + Identifiable.MAX_PASSENGERS);
            num = Identifiable.MAX_PASSENGERS;
        }
        for (int i = 0; i < num; i++) {
            System.out.println("--- Passenger " + (i + 1) + " ---");
            System.out.print("  Passenger ID: ");
            String pId = input.nextLine().trim();
            System.out.print("  Full Name: ");
            String pName = input.nextLine().trim();
            System.out.print("  Phone: ");
            String pPhone = input.nextLine().trim();
            System.out.print("  Email: ");
            String pEmail = input.nextLine().trim();
            appendPassenger(booking, new Passenger(pId, pName, pPhone, pEmail));
        }
        system.addBooking(booking);
        System.out.println("\nBooking created successfully:");
        System.out.println(booking);
        System.out.println("Total Bookings: " + Booking.getCount());
    }

    private static void displayAllBookings() {
        system.displayAllBookings();
    }

    private static void searchBooking() {
        System.out.print("Booking ID: ");
        int id = Integer.parseInt(input.nextLine().trim());
        Booking b = system.searchBookingById(id);
        if (b == null) {
            System.out.println("Booking not found.");
            return;
        }
        System.out.println(b);
    }

    // ─── Passenger array CRUD 
    private static void displayPassengers() {
        System.out.print("Booking ID: ");
        int id = Integer.parseInt(input.nextLine().trim());
        Booking booking = system.searchBookingById(id);
        if (booking == null) {
            System.out.println("Booking not found.");
            return;
        }
        Passenger[] passengers = booking.getPassengers();
        if (passengers == null || passengers.length == 0) {
            System.out.println("No passengers in this booking.");
            return;
        }
        System.out.println("Passengers in Booking " + booking.getBookingId() + ":");
        for (int i = 0; i < passengers.length; i++) {
            System.out.println("Passenger " + (i + 1) + ":");
            System.out.println(passengers[i]);
            System.out.println("------------------------------------------");
        }
    }

    private static void removePassenger() {
        System.out.print("Booking ID: ");
        int id = Integer.parseInt(input.nextLine().trim());
        Booking booking = system.searchBookingById(id);
        if (booking == null) {
            System.out.println("Booking not found.");
            return;
        }
        Passenger[] passengers = booking.getPassengers();
        if (passengers == null || passengers.length == 0) {
            System.out.println("No passengers to remove.");
            return;
        }
        for (int i = 0; i < passengers.length; i++) {
            System.out.println((i + 1) + ". " + passengers[i].getName());
        }
        System.out.print("Passenger number to remove: ");
        int index = Integer.parseInt(input.nextLine().trim()) - 1;
        if (index < 0 || index >= passengers.length) {
            System.out.println("Invalid selection.");
            return;
        }
        Passenger[] updated = new Passenger[passengers.length - 1];
        int j = 0;
        for (int i = 0; i < passengers.length; i++) {
            if (i != index) {
                updated[j] = passengers[i];
                j++;
            }
        }
        booking.setPassengers(updated);
        booking.setPassengerCount(updated.length);
        System.out.println("Passenger removed. Remaining: " + updated.length);
    }

    private static void searchPassengerInBooking() {
        System.out.print("Booking ID: ");
        int id = Integer.parseInt(input.nextLine().trim());
        Booking booking = system.searchBookingById(id);
        if (booking == null) {
            System.out.println("Booking not found.");
            return;
        }
        String searchName = readName("Passenger name to search: ");
        Passenger[] passengers = booking.getPassengers();
        boolean found = false;
        if (passengers != null) {
            for (int i = 0; i < passengers.length; i++) {
                if (passengers[i].getName().toLowerCase().contains(searchName.toLowerCase())) {
                    System.out.println("Found:");
                    System.out.println(passengers[i]);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No passenger found with that name.");
        }
    }

    // ─── instanceof + downcast 
    private static void checkLuxuryDiscount() {
        System.out.print("Vehicle ID: ");
        Vehicle v = system.findVehicleById(input.nextLine().trim());
        if (v == null) {
            System.out.println("Vehicle not found.");
            return;
        }
        if (v instanceof LuxuryCar) {
            LuxuryCar lc = (LuxuryCar) v;
            if (lc.qualifiesForDiscount()) {
                System.out.println(lc.getBrand() + " " + lc.getModel()
                        + " (Level " + lc.getLuxuryLevel() + ") qualifies for a VIP discount.");
            } else {
                System.out.println(lc.getBrand() + " " + lc.getModel()
                        + " (Level " + lc.getLuxuryLevel() + ") does not qualify for a discount.");
            }
        } else {
            System.out.println("Selected vehicle is not a Luxury Car.");
        }
    }

    
    private static void appendPassenger(Booking booking, Passenger newPassenger) {
        Passenger[] old = booking.getPassengers();
        Passenger[] updated = new Passenger[old.length + 1];
        for (int i = 0; i < old.length; i++) {
            updated[i] = old[i];
        }
        updated[old.length] = newPassenger;
        booking.setPassengers(updated);
        booking.setPassengerCount(updated.length);
    }

    // ─── Validation helpers 
    private static String readName(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            if (line.length() >= 2) {
                return line;
            } else {
                System.out.println("Invalid name. Letters and spaces only (at least 2 characters).");
            }
        }
    }

    // ─── File I/O
    // Saves all bookings to the text file.
    public static void saveToFile() {
        try {
            Formatter output = new Formatter("bookings.txt");
            if (system.getBookings().isEmpty()) {
                System.out.println("No bookings yet.");
            } else {
                for (Booking ele : system.getBookings()) {
                    output.format(ele.toString() + "\n");
                    output.format("\n---------------------------------------------\n");
                }
                System.out.println("All bookings saved to the text file bookings.txt");
            }
            output.close();
        } catch (SecurityException ex) {
            System.err.println("You do not have write access to this file.");
            System.err.println(ex);
        } catch (FileNotFoundException ex) {
            System.err.println("Error opening or creating file.");
            System.err.println(ex);
        }
    }

    //Reads the text file line by line and prints each line.
    public static void readFromFile() {
        try {
            Scanner fileIn = new Scanner(new File("bookings.txt"));
            while (fileIn.hasNextLine()) {
                System.out.println(fileIn.nextLine());
            }
            fileIn.close();
        } catch (FileNotFoundException ex) {
            System.err.println("Error opening or creating file.");
            System.err.println(ex);
        } catch (NoSuchElementException ex) {
            System.err.println("Error reading from file.");
            System.err.println(ex);
        } catch (IllegalStateException ex) {
            System.err.println("Error reading from file.");
            System.err.println(ex);
        }
    }

}
