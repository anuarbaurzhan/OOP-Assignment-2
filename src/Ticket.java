public class Ticket {

    private static int nextId = 1;

    private int id;
    private String eventName;
    private double price;
    private boolean available;

    private final Seat seat;
    private Customer customer;

    public Ticket(String eventName, double price,
                  int row, int seatNumber, Customer customer) {

        if (eventName == null || eventName.isEmpty()) {
            throw new IllegalArgumentException("Event name cannot be empty");
        }

        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }

        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }

        this.id = nextId++;
        this.eventName = eventName;
        this.price = price;
        this.available = true;

        this.seat = new Seat(row, seatNumber);
        this.customer = customer;
    }

    public double calculatePrice() {
        return price;
    }

    public String describe() {
        return "General ticket: " + eventName;
    }

    protected double basePrice() {
        return price;
    }

    public String getSeatInfo() {
        return seat.getSeatInfo();
    }

    public String getCustomerName() {
        return customer.getName();
    }

    public int getId() {
        return id;
    }

    public String getEventName() {
        return eventName;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "Ticket ID: " + id
                + ", Event: " + eventName
                + ", Price: " + price
                + ", Available: " + available
                + ", Seat: " + getSeatInfo()
                + ", Customer: " + getCustomerName();
    }
}