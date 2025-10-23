package ass2;

import java.util.ArrayList;
import java.util.List;

public class Booking {
    private int bookingId;
    private Customer customer;
    private Event event;
    private List<BookingItem> items;

    public Booking(int bookingId, Customer customer, Event event) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.event = event;
        this.items = new ArrayList<>();
    }

    public void addBookingItem(BookingItem item) {
        items.add(item);
    }

    public double calculateTotal() {
        double total = 0;
        for (BookingItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    public void displayBooking() {
        System.out.println("\nBooking ID: " + bookingId);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Event: " + event.getName());
        System.out.println("Seats Booked:");
        for (BookingItem item : items) {
            System.out.println(" - " + item);
        }
        System.out.println("Total: ₹" + calculateTotal());
    }

    public Event getEvent() {
        return event;
    }

    public List<BookingItem> getItems() {
        return items;
    }
}
