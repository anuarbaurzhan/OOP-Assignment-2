public class ConcertTicket extends Ticket {

    private String artistName;
    private double serviceFee;

    public ConcertTicket(String eventName, double price,
                         int row, int seatNumber,
                         Customer customer,
                         String artistName, double serviceFee) {

        super(eventName, price, row, seatNumber, customer);

        if (artistName == null || artistName.isEmpty()) {
            throw new IllegalArgumentException("Artist name cannot be empty");
        }

        if (serviceFee < 0) {
            throw new IllegalArgumentException("Service fee cannot be negative");
        }

        this.artistName = artistName;
        this.serviceFee = serviceFee;
    }

    @Override
    public double calculatePrice() {
        return super.calculatePrice() + serviceFee;
    }

    @Override
    public String describe() {
        return "Concert ticket: " + artistName;
    }

    public String getConcertInfo() {
        return "Artist: " + artistName
                + ", Service fee: " + serviceFee;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Artist: " + artistName
                + ", Service fee: " + serviceFee;
    }
}
