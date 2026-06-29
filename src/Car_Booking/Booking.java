package Car_Booking;

// A booking that links a passenger group, a driver, and a vehicle for a ride.
public class Booking implements Identifiable {

    private final int     BOOKING_ID;
    private String        pickupLocation;
    private String        dropoffLocation;
    private double        distance;
    private String        bookingDate;
    private String        status;
    private double        fare;
    private Driver        driver;
    private Passenger[]   passengers;
    private int           passengerCount;
    private static int    count;

    // empty constructor
    public Booking() {
        this("", "", 0.0, "", null);
    }

    
    public Booking(String pickupLocation, String dropoffLocation,
                   double distance, String bookingDate, Passenger[] passengers) {
        this.BOOKING_ID = generateId();
        setPickupLocation(pickupLocation);
        setDropoffLocation(dropoffLocation);
        setDistance(distance);
        setBookingDate(bookingDate);
        setPassengers(passengers);
        setPassengerCount(passengers != null ? passengers.length : 0);
        setStatus("Pending");
        setFare(0.0);
        setDriver(null);
        count++;
    }

    // Returns a random 4-digit booking ID.
    private int generateId() {
        int min = 1000;
        int max = 9999;
        return (int)(Math.random() * (max - min + 1)) + min;
    }

    public int         getBookingId()       { return BOOKING_ID; }
    public String      getPickupLocation()  { return pickupLocation; }
    public String      getDropoffLocation() { return dropoffLocation; }
    public double      getDistance()        { return distance; }
    public String      getBookingDate()     { return bookingDate; }
    public String      getStatus()          { return status; }
    public double      getFare()            { return fare; }
    public Driver      getDriver()          { return driver; }
    public Passenger[] getPassengers()      { return passengers; }
    public int         getPassengerCount()  { return passengerCount; }

    public static int  getCount()          { return count; }
    public static void setCount(int count) { Booking.count = count; }

    public void setPickupLocation(String pickupLocation)   { this.pickupLocation   = pickupLocation.trim(); }
    public void setDropoffLocation(String dropoffLocation) { this.dropoffLocation  = dropoffLocation.trim(); }
    public void setDistance(double distance) {
        if (distance < 0) throw new IllegalArgumentException("Distance cannot be negative");
        this.distance = distance;
    }
    public void setBookingDate(String bookingDate) { this.bookingDate = bookingDate.trim(); }
    public void setStatus(String status)           { this.status      = status.trim(); }
    public void setFare(double fare) {
        if (fare < 0) throw new IllegalArgumentException("Fare cannot be negative");
        this.fare = fare;
    }
    public void setDriver(Driver driver)               { this.driver     = driver; }
    public void setPassengers(Passenger[] passengers)  { this.passengers = passengers; }
    public void setPassengerCount(int passengerCount) {
        if (passengerCount < 0)
            throw new IllegalArgumentException("Passenger count cannot be negative");
        this.passengerCount = passengerCount;
    }

    /**
     * @return the driver's ID, or a message if no driver is assigned
     */
    public String getDriverId() {
        return driver != null ? driver.getDriverId() : "No driver assigned";
    }

    /**
     * Calculates the total fare from the driver's vehicle and trip distance.
     */
    public double getTotalFare() {
        if (driver != null && driver.getVehicle() != null) {
            return driver.getVehicle().calculateFare(distance);
        }
        return fare;
    }

    // Returns the booking ID as a String.
    @Override
    public String getId() {
        return String.valueOf(BOOKING_ID);
    }

    // Returns a brief summary of this booking.
    @Override
    public String getInfo() {
        return "Booking " + String.valueOf(BOOKING_ID) + ": " + pickupLocation + " to " + dropoffLocation;
    }

    @Override
    public String toString() {
        return String.format(
            "Booking ID: %d\nPickup: %s\nDropoff: %s\nDistance: %.2f km\n" +
            "Date: %s\nStatus: %s\nFare: %.2f SAR\nDriver: %s\nPassengers: %d",
            getBookingId(), getPickupLocation(), getDropoffLocation(), getDistance(),
            getBookingDate(), getStatus(), getFare(),
            driver != null ? driver.getName() : "Not assigned",
            getPassengerCount());
    }
}
