package Car_Booking;

// An electric car that charges based on its electricity cost per kilometre.
public class ElectricCar extends Car {

    private double batteryRange;
    private double chargingRate;

    // empty constructor
    public ElectricCar() {
        this("", "", "", "", false, "", 0.0, 0.0, 0.0);
    }

    public ElectricCar(String vehicleId, String brand, String model, String licensePlate,
                       boolean available, String carCategory, double pricePerKm,
                       double batteryRange, double chargingRate) {
        super(vehicleId, brand, model, licensePlate, available, carCategory, pricePerKm);
        setBatteryRange(batteryRange);
        setChargingRate(chargingRate);
    }

    public double getBatteryRange() { return batteryRange; }
    public double getChargingRate() { return chargingRate; }

    public void setBatteryRange(double batteryRange) {
        if (batteryRange < 0) throw new IllegalArgumentException("Battery range cannot be negative");
        this.batteryRange = batteryRange;
    }
    public void setChargingRate(double chargingRate) {
        if (chargingRate < 0) throw new IllegalArgumentException("Charging rate cannot be negative");
        this.chargingRate = chargingRate;
    }

    /**
     * Calculates fare based on electricity charging rate per kilometer.
     */
    @Override
    public double calculateFare(double distance) {
        return chargingRate * distance;
    }

    // Returns the vehicle type label.
    @Override
    public String getVehicleType() {
        return "Electric Car";
    }

    // Prints electric car-specific details.
    @Override
    public void showDetails() {
        System.out.println("Battery Range: " + batteryRange + " km | Charging Rate: " + chargingRate + " SAR/km");
    }

    // Returns true because all electric cars are eco-friendly.
    public boolean isEcoFriendly() {
        return true;
    }

    @Override
    public String toString() {
        return String.format("%s\nBattery Range: %.2f km\nCharging Rate: %.2f SAR/km",
            super.toString(), getBatteryRange(), getChargingRate());
    }
}
