package ass2;

import java.util.ArrayList;
import java.util.List;

public class Venue {
    private int venueId;
    private String name;
    private String location;
    private List<Seat> seats;

    public Venue(int venueId, String name, String location) {
        this.venueId = venueId;
        this.name = name;
        this.location = location;
        this.seats = new ArrayList<>();
    }

    public void addSeat(Seat seat) {
        seats.add(seat);
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public List<Seat> getAvailableSeats() {
        List<Seat> available = new ArrayList<>();
        for (Seat s : seats) {
            if (s.isAvailable()) available.add(s);
        }
        return available;
    }

    public void displaySeatMap() {
        System.out.println("\nSeat Map for " + name + ":");
        for (Seat s : seats) {
            System.out.println(s);
        }
    }

    public String getName() {
        return name;
    }
}

