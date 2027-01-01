package package1;

public class Concert extends Event {

    public Concert(String eventName, int ticketPrice, String venueAddress) {
        super(eventName, ticketPrice, venueAddress);
    }

    public void displayDetails() {
        System.out.println("Displaying Details");
    }

    ///  we cannot have a final abstract class as final does not allow inheritance and abstract need to have abstract classes
}
