package Car_Booking;

// A standard car vehicle with a fixed price per kilometre.
public class Car extends Vehicle {

    private String carCategory;
    private double pricePerKm;

    // empty constructor
    public Car() {
        this("", "", "", "", false, "", 0.0);
    }
      // full constructor
    public Car(String vehicleId, String brand, String model, String licensePlate,
               boolean available, String carCategory, double pricePerKm) {
        super(vehicleId, brand, model, licensePlate, available);
        setCarCategory(carCategory);
        setPricePerKm(pricePerKm);
    }

    public String getCarCategory() { return carCategory; }
    public double getPricePerKm()  { return pricePerKm; }

    public void setCarCategory(String carCategory) { this.carCategory = carCategory.trim(); }
    public void setPricePerKm(double pricePerKm) {
        if (pricePerKm < 0) throw new IllegalArgumentException("Price per km cannot be negative");
        this.pricePerKm = pricePerKm;
    }

    /**
     * Calculates fare as price per kilometer multiplied by distance.
     */
    @Override
    public double calculateFare(double distance) {
        return pricePerKm * distance;
    }

    // Returns the vehicle type label.
    @Override
    public String getVehicleType() {
        return "Car";
    }

    // Prints car-specific details.
    @Override
    public void showDetails() {
        System.out.println("Car Category: " + carCategory + " | Price/km: " + pricePerKm + " SAR");
    }

    @Override
    public String toString() {
        return String.format("%s\nCar Category: %s\nPrice/km: %.2f SAR",
            super.toString(), getCarCategory(), getPricePerKm());
    }
}
