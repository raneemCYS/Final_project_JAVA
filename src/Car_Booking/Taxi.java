package Car_Booking;

// A taxi vehicle that charges a per-kilometre base fare.
public class Taxi extends Vehicle {

    private String taxiType;
    private double baseFare;

    // empty constructor
    public Taxi() {
        this("", "", "", "", false, "", 0.0);
    }
    // full constructor

    public Taxi(String vehicleId, String brand, String model, String licensePlate,
            boolean available, String taxiType, double baseFare) {
        super(vehicleId, brand, model, licensePlate, available);
        setTaxiType(taxiType);
        setBaseFare(baseFare);
    }

    public String getTaxiType() { return taxiType; }
    public double getBaseFare() { return baseFare; }

    public void setTaxiType(String taxiType) { this.taxiType = taxiType.trim(); }
    public void setBaseFare(double baseFare) {
        if (baseFare < 0) throw new IllegalArgumentException("Base fare cannot be negative");
        this.baseFare = baseFare;
    }

    /**
     * Calculates fare as base fare multiplied by distance.
     */
    @Override
    public double calculateFare(double distance) {
        return baseFare * distance;
    }

    // Returns the vehicle type label.
    @Override
    public String getVehicleType() {
        return "Taxi";
    }

    // Prints taxi-specific details.
    @Override
    public void showDetails() {
        System.out.println("Taxi Type: " + taxiType + " | Base Fare/km: " + baseFare + " SAR");
    }

    @Override
    public String toString() {
        return String.format("%s\nTaxi Type: %s\nBase Fare/km: %.2f SAR",
            super.toString(), getTaxiType(), getBaseFare());
    }
}
