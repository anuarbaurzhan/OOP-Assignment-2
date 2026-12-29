public class TrainTicket extends Ticket {

    private String trainNumber;
    private double luggageFee;

    public TrainTicket(String eventName, double price,
                       int row, int seatNumber,
                       Customer customer,
                       String trainNumber, double luggageFee) {

        super(eventName, price, row, seatNumber, customer);

        if (trainNumber == null || trainNumber.isEmpty()) {
            throw new IllegalArgumentException("Train number cannot be empty");
        }

        if (luggageFee < 0) {
            throw new IllegalArgumentException("Luggage fee cannot be negative");
        }

        this.trainNumber = trainNumber;
        this.luggageFee = luggageFee;
    }

    @Override
    public double calculatePrice() {
        return super.calculatePrice() + luggageFee;
    }

    @Override
    public String describe() {
        return "Train ticket: " + trainNumber;
    }

    public String getTrainInfo() {
        return "Train number: " + trainNumber
                + ", Luggage fee: " + luggageFee;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Train number: " + trainNumber
                + ", Luggage fee: " + luggageFee;
    }
}
