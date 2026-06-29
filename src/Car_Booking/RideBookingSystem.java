package Car_Booking;

import java.util.ArrayList;

// Manages all vehicles, drivers, and bookings in the taxi ride system.
public class RideBookingSystem {

    private ArrayList<Vehicle> vehicles;
    private ArrayList<Driver>  drivers;
    private ArrayList<Booking> bookings;

    // empty constructor
    public RideBookingSystem() {
        this(new ArrayList<Vehicle>(), new ArrayList<Driver>(), new ArrayList<Booking>());
    }

    public RideBookingSystem(ArrayList<Vehicle> vehicles,
                             ArrayList<Driver>  drivers,
                             ArrayList<Booking> bookings) {
        setVehicles(vehicles);
        setDrivers(drivers);
        setBookings(bookings);
    }

    public ArrayList<Vehicle> getVehicles() { return vehicles; }
    public ArrayList<Driver>  getDrivers()  { return drivers; }
    public ArrayList<Booking> getBookings() { return bookings; }

    public void setVehicles(ArrayList<Vehicle> vehicles) { this.vehicles = vehicles; }
    public void setDrivers(ArrayList<Driver>   drivers)  { this.drivers  = drivers; }
    public void setBookings(ArrayList<Booking> bookings) { this.bookings = bookings; }

    public void addVehicle(Vehicle v) { vehicles.add(v); }
    public void addDriver(Driver d)   { drivers.add(d); }
    public void addBooking(Booking b) { bookings.add(b); }

    public void removeVehicle(Vehicle v) { vehicles.remove(v); }
    public void removeDriver(Driver d)   { drivers.remove(d); }
    public void removeBooking(Booking b) { bookings.remove(b); }

    public void displayAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found.");
            return;
        }
        for (Vehicle v : vehicles) {
            System.out.println("Type: " + v.getVehicleType());
            System.out.println(v);
          
            System.out.println("------------------------------------------");
        }
    }

    public void displayAllDrivers() {
        if (drivers.isEmpty()) {
            System.out.println("No drivers found.");
            return;
        }
        for (Driver d : drivers) {
            System.out.println(d);
            System.out.println("------------------------------------------");
        }
    }

    public void displayAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        for (Booking b : bookings) {
            System.out.println(b);
            System.out.println("==========================================");
        }
    }

     //Searches for a booking whose ID contains the given String
     
    public Booking searchBookingById(int id) {
        for (Booking b : bookings) {
            if (b.getBookingId() == id) {
                return b;
            }
        }
        return null;
    }

    
     //Searches vehicles whose brand contains the given keyword
     
    public Vehicle searchVehicleByBrand(String keyword) {
        for (Vehicle v : vehicles) {
            if (v.getBrand().toLowerCase().contains(keyword.toLowerCase())) {
                return v;
            }
        }
        return null;
    }

    
    //Calculates the total revenue from all booking
     
    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Booking b : bookings) {
            total += b.getTotalFare();
        }
        return total;
    }

    
     //Finds a vehicle  by exact ID
     
    public Vehicle findVehicleById(String id) {
        for (Vehicle v : vehicles) {
            if (v.getVehicleId().equalsIgnoreCase(id)) {
                return v;
            }
        }
        return null;
    }

      //Find a driver by exact Id
     
    public Driver findDriverById(String id) {
        for (Driver d : drivers) {
            if (d.getDriverId().equalsIgnoreCase(id)) {
                return d;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return String.format("Vehicles: %d | Drivers: %d | Bookings: %d",
            vehicles.size(), drivers.size(), bookings.size());
    }
}
