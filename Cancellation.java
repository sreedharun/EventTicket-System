package ass2;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Cancellation {
    private int cancelId;
    private Booking booking;
    private LocalDate cancelDate;
    private double refundAmount;

    public Cancellation(int cancelId, Booking booking) {
        this.cancelId = cancelId;
        this.booking = booking;
        this.cancelDate = LocalDate.now();
        this.refundAmount = calculateRefund();
    }

    public double calculateRefund() {
        double total = booking.calculateTotal();
        long daysLeft = ChronoUnit.DAYS.between(LocalDate.now(), booking.getEvent().getDate());
        if (daysLeft <= 3) {
            return total * 0.9; 
        }
        return total;
    }

    public void displayCancellation() {
        System.out.println("\nCancellation ID: " + cancelId);
        System.out.println("Refund Amount: ₹" + refundAmount);
    }
}

