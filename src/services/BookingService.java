package services;

import models.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Service class for managing bookings
 */
public class BookingService {
    private List<Booking> bookings;

    public BookingService() {
        this.bookings = new ArrayList<>();
    }

    public Booking createBooking(Passenger passenger, Flight flight, Seat seat) {
        if (seat.isBooked()) {
            System.out.println("Error: This seat is already booked!");
            return null;
        }

        Booking booking = new Booking(passenger, flight, seat);
        bookings.add(booking);
        return booking;
    }

    public boolean confirmBooking(String bookingId, String paymentMethod) {
        Booking booking = getBookingById(bookingId);
        if (booking != null && booking.getPaymentStatus().equals("Pending")) {
            booking.confirmPayment();
            return true;
        }
        return false;
    }

    public Booking getBookingById(String bookingId) {
        for (Booking booking : bookings) {
            if (booking.getBookingId().equals(bookingId)) {
                return booking;
            }
        }
        return null;
    }

    public List<Booking> getAllBookings() {
        return bookings;
    }

    public List<Booking> getBookingsByPassenger(String email) {
        List<Booking> passengerBookings = new ArrayList<>();
        for (Booking booking : bookings) {
            if (booking.getPassenger().getEmail().equalsIgnoreCase(email)) {
                passengerBookings.add(booking);
            }
        }
        return passengerBookings;
    }

    public void displayAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("\nNo bookings found!");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                              ALL BOOKINGS                                                  ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════════════════════════════════════════════╣");
        
        for (Booking booking : bookings) {
            System.out.println("  " + booking.toString());
        }
        System.out.println("╚════════════════════════════════════════════════════════════════════════════════════════════════════════════╝");
    }
}
