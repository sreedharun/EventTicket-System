package ass2;

public class BookingItem {
    private Seat seat;
    private double price;

    public BookingItem(Seat seat, double price) {
        this.seat = seat;
        this.price = price;
    }

    public Seat getSeat() {
        return seat;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return seat.getSeatNumber() + " - ₹" + price;
    }
}

