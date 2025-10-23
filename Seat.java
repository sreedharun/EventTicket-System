package ass2;

public class Seat {
    private int seatId;
    private String seatNumber;
    private boolean isAvailable;

    public Seat(int seatId, String seatNumber) {
        this.seatId = seatId;
        this.seatNumber = seatNumber;
        this.isAvailable = true;
    }

    public boolean book() {
        if (isAvailable) {
            isAvailable = false;
            return true;
        }
        return false;
    }

    public void cancel() {
        isAvailable = true;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    @Override
    public String toString() {
        return seatNumber + " - " + (isAvailable ? "Available" : "Booked");
    }
}
