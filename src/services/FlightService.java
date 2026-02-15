package services;

import models.Flight;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for managing flights
 */
public class FlightService {
    private List<Flight> flights;

    public FlightService() {
        this.flights = new ArrayList<>();
        initializeSampleFlights();
    }

    private void initializeSampleFlights() {
        // Sample flights for demonstration
        flights.add(new Flight("AI101", "Air India", "Delhi", "Mumbai",
                LocalDateTime.of(2026, 3, 1, 8, 0),
                LocalDateTime.of(2026, 3, 1, 10, 30),
                5000.0, 54));

        flights.add(new Flight("BA202", "British Airways", "London", "New York",
                LocalDateTime.of(2026, 3, 2, 14, 0),
                LocalDateTime.of(2026, 3, 2, 22, 0),
                45000.0, 54));

        flights.add(new Flight("EK303", "Emirates", "Dubai", "Singapore",
                LocalDateTime.of(2026, 3, 3, 10, 0),
                LocalDateTime.of(2026, 3, 3, 18, 30),
                35000.0, 54));

        flights.add(new Flight("SG404", "SpiceJet", "Bangalore", "Goa",
                LocalDateTime.of(2026, 3, 4, 6, 0),
                LocalDateTime.of(2026, 3, 4, 7, 30),
                3500.0, 54));

        flights.add(new Flight("QR505", "Qatar Airways", "Doha", "Paris",
                LocalDateTime.of(2026, 3, 5, 16, 0),
                LocalDateTime.of(2026, 3, 5, 23, 0),
                40000.0, 54));

        flights.add(new Flight("LH606", "Lufthansa", "Frankfurt", "Tokyo",
                LocalDateTime.of(2026, 3, 6, 12, 0),
                LocalDateTime.of(2026, 3, 7, 8, 0),
                55000.0, 54));
    }

    public List<Flight> getAllFlights() {
        return flights;
    }

    public Flight getFlightByNumber(String flightNumber) {
        for (Flight flight : flights) {
            if (flight.getFlightNumber().equalsIgnoreCase(flightNumber)) {
                return flight;
            }
        }
        return null;
    }

    public List<Flight> searchFlights(String origin, String destination) {
        return flights.stream()
                .filter(f -> f.getOrigin().equalsIgnoreCase(origin) &&
                        f.getDestination().equalsIgnoreCase(destination))
                .collect(Collectors.toList());
    }

    public List<Flight> getAvailableFlights() {
        return flights.stream()
                .filter(f -> f.getAvailableSeatsCount() > 0)
                .collect(Collectors.toList());
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public void displayAllFlights() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                            AVAILABLE FLIGHTS                                               ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("  Flight No  | Airline              | Route            | Departure        | Arrival          | Price  | Seats   ");
        System.out.println("──────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        
        for (Flight flight : flights) {
            System.out.println("  " + flight.toString());
        }
        System.out.println("╚════════════════════════════════════════════════════════════════════════════════════════════════════════════╝");
    }
}
