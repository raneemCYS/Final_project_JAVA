package Car_Booking;

// A luxury car with a premium fare rate and a loyalty discount check.
public class LuxuryCar extends Vehicle {

    private int    luxuryLevel;
    private double premiumRate;

    // empty constructor
    public LuxuryCar() {
        this("", "", "", "", false, 0, 0.0);
    }

    
    public LuxuryCar(String vehicleId, String brand, String model, String licensePlate,
                     boolean available, int luxuryLevel, double premiumRate) {
        super(vehicleId, brand, model, licensePlate, available);
        setLuxuryLevel(luxuryLevel);
        setPremiumRate(premiumRate);
    }

    public int    getLuxuryLevel() { return luxuryLevel; }
    public double getPremiumRate() { return premiumRate; }

    public void setLuxuryLevel(int luxuryLevel) {
        if (luxuryLevel < 0) throw new IllegalArgumentException("Luxury level cannot be negative");
        this.luxuryLevel = luxuryLevel;
    }
    public void setPremiumRate(double premiumRate) {
        if (premiumRate < 0) throw new IllegalArgumentException("Premium rate cannot be negative");
        this.premiumRate = premiumRate;
    }

    /**
     * Calculates fare as premium rate multiplied by distance.
     */
    @Override
    public double calculateFare(double distance) {
        return premiumRate * distance;
    }

    // Returns the vehicle type label.
    @Override
    public String getVehicleType() {
        return "Luxury Car";
    }

    // Prints luxury car-specific details.
    @Override
    public void showDetails() {
        System.out.println("Luxury Level: " + luxuryLevel + " | Premium Rate/km: " + premiumRate + " SAR");
    }

    /**
     * Returns true if this car qualifies for a VIP discount (luxury level >= 3).
     */
    public boolean qualifiesForDiscount() {
        return luxuryLevel >= 3;
    }

    @Override
    public String toString() {
        return String.format("%s\nLuxury Level: %d\nPremium Rate/km: %.2f SAR",
            super.toString(), getLuxuryLevel(), getPremiumRate());
    }
}
