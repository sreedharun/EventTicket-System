package ass2;

import java.time.LocalDate;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Venue> venues = new ArrayList<>();
        List<Event> events = new ArrayList<>();
        List<Customer> customers = new ArrayList<>();
        List<Booking> bookings = new ArrayList<>();
        List<Cancellation> cancellations = new ArrayList<>();

        int bookingCounter = 1;

        while (true) {
            System.out.println("\n=== Event Ticketing System ===");
            System.out.println("1. Add Venue & Seats");
            System.out.println("2. Add Event");
            System.out.println("3. Add Customer");
            System.out.println("4. Book Seats");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Display Events & Availability");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Venue name: ");
                    String vname = sc.nextLine();
                    System.out.print("Location: ");
                    String loc = sc.nextLine();
                    System.out.print("Number of seats: ");
                    int count = sc.nextInt();
                    Venue v = new Venue(venues.size() + 1, vname, loc);
                    for (int i = 1; i <= count; i++) {
                        v.addSeat(new Seat(i, "S" + i));
                    }
                    venues.add(v);
                    System.out.println("Venue added successfully.");
                    break;

                case 2:
                    if (venues.isEmpty()) {
                        System.out.println("Add a venue first.");
                        break;
                    }
                    System.out.print("Event name: ");
                    String ename = sc.nextLine();
                    System.out.print("Event date (YYYY-MM-DD): ");
                    LocalDate date = LocalDate.parse(sc.nextLine());
                    System.out.println("Available Venues:");
                    for (int i = 0; i < venues.size(); i++) {
                        System.out.println((i + 1) + ". " + venues.get(i).getName());
                    }
                    System.out.print("Choose venue number: ");
                    int vid = sc.nextInt();
                    Event e = new Event(events.size() + 1, ename, date, venues.get(vid - 1));
                    events.add(e);
                    System.out.println("Event added successfully.");
                    break;

                case 3:
                    System.out.print("Customer name: ");
                    String cname = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    customers.add(new Customer(customers.size() + 1, cname, email));
                    System.out.println("Customer added successfully.");
                    break;

                case 4:
                    if (events.isEmpty() || customers.isEmpty()) {
                        System.out.println("Add events and customers first.");
                        break;
                    }
                    for (Event ev : events) {
                        ev.displayEventDetails();
                    }
                    System.out.print("Choose Event ID: ");
                    int eid = sc.nextInt();
                    Event event = events.get(eid - 1);
                    event.getVenue().displaySeatMap();
                    sc.nextLine();
                    System.out.print("Enter seat numbers to book (comma separated): ");
                    String[] seatsToBook = sc.nextLine().split(",");
                    System.out.print("Enter Customer ID: ");
                    int cid = sc.nextInt();
                    Customer cust = customers.get(cid - 1);

                    Booking booking = new Booking(bookingCounter++, cust, event);
                    for (String seatNum : seatsToBook) {
                        seatNum = seatNum.trim();
                        for (Seat s : event.getVenue().getSeats()) {
                            if (s.getSeatNumber().equals(seatNum)) {
                                if (s.book()) {
                                    booking.addBookingItem(new BookingItem(s, 500));
                                } else {
                                    System.out.println("Seat " + seatNum + " is already booked.");
                                }
                            }
                        }
                    }
                    bookings.add(booking);
                    booking.displayBooking();
                    break;

                case 5:
                    System.out.print("Enter Booking ID to cancel: ");
                    int bid = sc.nextInt();
                    if (bid > 0 && bid <= bookings.size()) {
                        Booking b = bookings.get(bid - 1);
                        for (BookingItem item : b.getItems()) {
                            item.getSeat().cancel();
                        }
                        Cancellation cancel = new Cancellation(cancellations.size() + 1, b);
                        cancellations.add(cancel);
                        cancel.displayCancellation();
                    } else {
                        System.out.println("Invalid booking ID.");
                    }
                    break;

                case 6:
                    for (Event ev : events) {
                        ev.displayEventDetails();
                        System.out.println("Available Seats: " + ev.getAvailableSeats().size());
                        ev.getVenue().displaySeatMap();
                    }
                    break;

                case 7:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
