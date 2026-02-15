package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Flight with all its details
 */
public class Flight {
    private String flightNumber;
    private String airline;
    private String origin;
    private String destination;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double basePrice;
    private int totalSeats;
    private List<Seat> seats;

    public Flight(String flightNumber, String airline, String origin, String destination,
                  LocalDateTime departureTime, LocalDateTime arrivalTime, double basePrice, int totalSeats) {
        this.flightNumber = flightNumber;
        this.airline = airline;
        this.origin = origin;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.basePrice = basePrice;
        this.totalSeats = totalSeats;
        this.seats = new ArrayList<>();
        initializeSeats();
    }

    private void initializeSeats() {
        // Business Class (Rows 1-3, 12 seats)
        for (int row = 1; row <= 3; row++) {
            for (char seatLetter : new char[]{'A', 'B', 'C', 'D'}) {
                seats.add(new Seat(row + "" + seatLetter, "Business", basePrice * 2));
            }
        }

        // Economy Class (Rows 4-10, remaining seats)
        for (int row = 4; row <= 10; row++) {
            for (char seatLetter : new char[]{'A', 'B', 'C', 'D', 'E', 'F'}) {
                seats.add(new Seat(row + "" + seatLetter, "Economy", basePrice));
            }
        }
    }

    public List<Seat> getAvailableSeats() {
        List<Seat> availableSeats = new ArrayList<>();
        for (Seat seat : seats) {
            if (!seat.isBooked()) {
                availableSeats.add(seat);
            }
        }
        return availableSeats;
    }

    public Seat getSeatByNumber(String seatNumber) {
        for (Seat seat : seats) {
            if (seat.getSeatNumber().equalsIgnoreCase(seatNumber)) {
                return seat;
            }
        }
        return null;
    }

    public int getAvailableSeatsCount() {
        return getAvailableSeats().size();
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getAirline() {
        return airline;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        return String.format("%-10s | %-20s | %s -> %s | %s | %s | $%.2f | Available: %d/%d",
                flightNumber, airline, origin, destination,
                departureTime.format(formatter), arrivalTime.format(formatter),
                basePrice, getAvailableSeatsCount(), totalSeats);
    }
}
