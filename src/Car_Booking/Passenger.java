package Car_Booking;

// A passenger who travels in a booked ride.
public class Passenger {

    private final String PASSENGER_ID;
    private final String passengerRef;
    private String name;
    private String phoneNumber;
    private String email;
    private static int count;

    // empty constructor
    public Passenger() {
        this("", "", "", "");
    }

    /**
     * Full constructor.
     */
    public Passenger(String passengerId, String name, String phoneNumber, String email) {
        this.PASSENGER_ID = passengerId;
        setName(name);
        setPhoneNumber(phoneNumber);
        setEmail(email);
        this.passengerRef = generatePassengerRef();
        count++;
    }

    public String getPassengerId()  { return PASSENGER_ID; }
    public String getPassengerRef() { return passengerRef; }
    public String getName()         { return name; }
    public String getPhoneNumber()  { return phoneNumber; }
    public String getEmail()        { return email; }

    public static int  getCount()              { return count; }
    public static void setCount(int count)     { Passenger.count = count; }

    public void setName(String name)               { this.name = name.trim(); }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber.trim(); }
    public void setEmail(String email)             { this.email = email.trim().toLowerCase(); }

    
    private String generatePassengerRef() {
        String namePart = "";
        if (name != null && name.length() >= 2) {
            namePart = name.substring(0, 2);
        }
        String idPart = "";
        if (PASSENGER_ID != null && PASSENGER_ID.length() >= 2) {
            idPart = PASSENGER_ID.substring(PASSENGER_ID.length() - 2);
        }
        return (namePart + idPart).toUpperCase();
    }

    @Override
    public String toString() {
        return String.format(
            "Passenger ID: %s\nPassenger Ref: %s\nName: %s\nPhone: %s\nEmail: %s",
            getPassengerId(), getPassengerRef(), getName(), getPhoneNumber(), getEmail());
    }
}
