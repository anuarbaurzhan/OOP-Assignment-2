public class VIPConcertTicket extends ConcertTicket {

    private double vipFee;

    public VIPConcertTicket(String eventName, double price,
                            int row, int seatNumber,
                            Customer customer,
                            String artistName, double serviceFee,
                            double vipFee) {

        super(eventName, price, row, seatNumber,
                customer, artistName, serviceFee);

        if (vipFee < 0) {
            throw new IllegalArgumentException("VIP fee cannot be negative");
        }

        this.vipFee = vipFee;
    }

    @Override
    public double calculatePrice() {
        return super.calculatePrice() + vipFee;
    }

    public String getVIPInfo() {
        return "VIP fee: " + vipFee;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", VIP fee: " + vipFee;
    }
}
