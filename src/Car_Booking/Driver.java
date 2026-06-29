package Car_Booking;

// A driver who operates a vehicle and fulfils bookings.
public class Driver {

    private final String DRIVER_ID;
    private String  name;
    private String  phoneNumber;
    private double  rating;
    private Vehicle vehicle;

    // empty constructor
    public Driver() {
        this("", "", "", 0.0, null);
    }

    public Driver(String driverId, String name, String phoneNumber,
                  double rating, Vehicle vehicle) {
        this.DRIVER_ID = driverId;
        setName(name);
        setPhoneNumber(phoneNumber);
        setRating(rating);
        setVehicle(vehicle);
    }

    public String  getDriverId()    { return DRIVER_ID; }
    public String  getName()        { return name; }
    public String  getPhoneNumber() { return phoneNumber; }
    public double  getRating()      { return rating; }
    public Vehicle getVehicle()     { return vehicle; }

    public void setName(String name)               { this.name = name.trim(); }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber.trim(); }
    public void setRating(double rating) {
        if (rating < 0 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 0.0 and 5.0");

        } else {
            this.rating = rating;
        }
    }
    public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }

    /**
     * return a brief description of the assigned vehicle, or a message if none is assigned
     */
    public String getVehicleInfo() {
        return vehicle != null ? vehicle.getInfo() : "No vehicle assigned";
    }

    @Override
    public String toString() {
        return String.format(
            "Driver ID: %s\nName: %s\nPhone: %s\nRating: %.1f\nVehicle: %s",
            getDriverId(), getName(), getPhoneNumber(), getRating(), getVehicleInfo());
    }
}
