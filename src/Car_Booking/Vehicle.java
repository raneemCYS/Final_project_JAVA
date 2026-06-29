package Car_Booking;

// An abstract vehicle in the taxi ride booking system.
public abstract class Vehicle implements Identifiable {

    private final String VEHICLE_ID;
    private String brand;
    private String model;
    private String licensePlate;
    private boolean available;
    private static int totalVehicles;

    // empty constructor
    public Vehicle() {
        this("", "", "", "", false);
    }

    
    public Vehicle(String vehicleId, String brand, String model,
                   String licensePlate, boolean available) {
        this.VEHICLE_ID   = vehicleId;
        setBrand(brand);
        setModel(model);
        setLicensePlate(licensePlate);
        setAvailable(available);
        totalVehicles++;
    }

    public String  getVehicleId()    { return VEHICLE_ID; }
    public String  getBrand()        { return brand; }
    public String  getModel()        { return model; }
    public String  getLicensePlate() { return licensePlate; }
    public boolean isAvailable()     { return available; }

    public void setBrand(String brand)               { this.brand = brand.trim(); }
    public void setModel(String model)               { this.model = model.trim(); }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate.trim().toUpperCase(); }
    public void setAvailable(boolean available)      { this.available = available; }

    public static int  getTotalVehicles()   { return totalVehicles; }
    public static void resetTotalVehicles() { totalVehicles = 0; }

    /**
     * Calculates the fare for a given distance.
     * return total fare amount
     */
    public abstract double calculateFare(double distance);

    // Returns the type name of this vehicle.
    public abstract String getVehicleType();

    // Prints vehicle-specific details.
    public abstract void showDetails();

    // Returns the vehicle ID.
    @Override
    public String getId() {
        return VEHICLE_ID;
    }

    // Returns a brief description of this vehicle.
    @Override
    public String getInfo() {
        return getVehicleType() + ": " + getBrand() + " " + getModel();
    }

    @Override
    public String toString() {
        return String.format(
            "Vehicle ID: %s\nBrand: %s\nModel: %s\nLicense Plate: %s\nAvailable: %b",
            getVehicleId(), getBrand(), getModel(), getLicensePlate(), isAvailable());
    }
}
