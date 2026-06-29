package Car_Booking;

// Identifies any bookable or drivable entity in the system.
public interface Identifiable {
    public static final int MAX_PASSENGERS = 4;
    public abstract String getId();
    public abstract String getInfo();
}
