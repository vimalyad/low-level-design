package package1;

public abstract class Event {
    private final String eventName;
    private final int ticketPrice;
    private final String venueAddress;

    public Event(String eventName, int ticketPrice, String venueAddress) {
        this.eventName = eventName;
        this.ticketPrice = ticketPrice;
        this.venueAddress = venueAddress;
    }

    ///  abstract methods are methods which we want the children to have (mandatory)
    ///  abstract classes cannot have constructors means no object is possible
    /// abstract static methods cannot be created as it can't be overridden

    public abstract void displayDetails();
}
