public class Seat {

    private int row;
    private int seatNumber;

    public Seat(int row, int seatNumber) {

        if (row <= 0) {
            throw new IllegalArgumentException("Row must be positive");
        }

        if (seatNumber <= 0) {
            throw new IllegalArgumentException("Seat number must be positive");
        }

        this.row = row;
        this.seatNumber = seatNumber;
    }

    public String getSeatInfo() {
        return "Row: " + row + ", Seat: " + seatNumber;
    }
}