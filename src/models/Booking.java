package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

/**
 * Represents a Flight Booking
 */
public class Booking {
    private String bookingId;
    private Passenger passenger;
    private Flight flight;
    private Seat seat;
    private double totalAmount;
    private String paymentStatus;
    private LocalDateTime bookingDateTime;

    public Booking(Passenger passenger, Flight flight, Seat seat) {
        this.bookingId = generateBookingId();
        this.passenger = passenger;
        this.flight = flight;
        this.seat = seat;
        this.totalAmount = seat.getPrice();
        this.paymentStatus = "Pending";
        this.bookingDateTime = LocalDateTime.now();
    }

    private String generateBookingId() {
        Random random = new Random();
        return "BK" + System.currentTimeMillis() + random.nextInt(1000);
    }

    public void confirmPayment() {
        this.paymentStatus = "Confirmed";
        seat.bookSeat();
    }

    public String getBookingId() {
        return bookingId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public Seat getSeat() {
        return seat;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public LocalDateTime getBookingDateTime() {
        return bookingDateTime;
    }

    public String getBookingDetails() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        StringBuilder details = new StringBuilder();
        details.append("\n╔════════════════════════════════════════════════════════════════╗\n");
        details.append("║                      BOOKING CONFIRMATION                      ║\n");
        details.append("╠════════════════════════════════════════════════════════════════╣\n");
        details.append(String.format("║ Booking ID       : %-43s ║\n", bookingId));
        details.append(String.format("║ Booking Date     : %-43s ║\n", bookingDateTime.format(formatter)));
        details.append("╠════════════════════════════════════════════════════════════════╣\n");
        details.append("║                     PASSENGER DETAILS                          ║\n");
        details.append("╠════════════════════════════════════════════════════════════════╣\n");
        details.append(String.format("║ Name             : %-43s ║\n", passenger.getFullName()));
        details.append(String.format("║ Email            : %-43s ║\n", passenger.getEmail()));
        details.append(String.format("║ Phone            : %-43s ║\n", passenger.getPhoneNumber()));
        details.append(String.format("║ Passport         : %-43s ║\n", passenger.getPassportNumber()));
        details.append("╠════════════════════════════════════════════════════════════════╣\n");
        details.append("║                      FLIGHT DETAILS                            ║\n");
        details.append("╠════════════════════════════════════════════════════════════════╣\n");
        details.append(String.format("║ Flight Number    : %-43s ║\n", flight.getFlightNumber()));
        details.append(String.format("║ Airline          : %-43s ║\n", flight.getAirline()));
        details.append(String.format("║ Route            : %-20s -> %-20s ║\n", flight.getOrigin(), flight.getDestination()));
        details.append(String.format("║ Departure        : %-43s ║\n", flight.getDepartureTime().format(formatter)));
        details.append(String.format("║ Arrival          : %-43s ║\n", flight.getArrivalTime().format(formatter)));
        details.append(String.format("║ Seat Number      : %-43s ║\n", seat.getSeatNumber()));
        details.append(String.format("║ Seat Class       : %-43s ║\n", seat.getSeatClass()));
        details.append("╠════════════════════════════════════════════════════════════════╣\n");
        details.append("║                     PAYMENT DETAILS                            ║\n");
        details.append("╠════════════════════════════════════════════════════════════════╣\n");
        details.append(String.format("║ Total Amount     : $%-42.2f ║\n", totalAmount));
        details.append(String.format("║ Payment Status   : %-43s ║\n", paymentStatus));
        details.append("╚════════════════════════════════════════════════════════════════╝\n");
        return details.toString();
    }

    @Override
    public String toString() {
        return String.format("Booking ID: %s | Passenger: %s | Flight: %s | Seat: %s | Amount: $%.2f | Status: %s",
                bookingId, passenger.getFullName(), flight.getFlightNumber(), seat.getSeatNumber(), totalAmount, paymentStatus);
    }
}
