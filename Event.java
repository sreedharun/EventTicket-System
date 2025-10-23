package ass2;

import java.time.LocalDate;
import java.util.List;

public class Event {
    private int eventId;
    private String name;
    private LocalDate date;
    private Venue venue;

    public Event(int eventId, String name, LocalDate date, Venue venue) {
        this.eventId = eventId;
        this.name = name;
        this.date = date;
        this.venue = venue;
    }

    public List<Seat> getAvailableSeats() {
        return venue.getAvailableSeats();
    }

    public void displayEventDetails() {
        System.out.println("\nEvent ID: " + eventId);
        System.out.println("Name: " + name);
        System.out.println("Date: " + date);
        System.out.println("Venue: " + venue.getName());
    }

    public Venue getVenue() {
        return venue;
    }

    public String getName() {
        return name;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getEventId() {
        return eventId;
    }
}
