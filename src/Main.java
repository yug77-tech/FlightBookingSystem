import models.*;
import services.*;
import java.util.List;
import java.util.Scanner;

/**
 * Main class for Flight Booking System
 * Java Development Internship Task - Flight Booking System
 */
public class Main {
    private static FlightService flightService = new FlightService();
    private static BookingService bookingService = new BookingService();
    private static PaymentService paymentService = new PaymentService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        displayWelcomeBanner();
        
        boolean running = true;
        while (running) {
            displayMainMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    viewAllFlights();
                    break;
                case "2":
                    searchFlights();
                    break;
                case "3":
                    bookFlight();
                    break;
                case "4":
                    viewBookings();
                    break;
                case "5":
                    viewBookingDetails();
                    break;
                case "6":
                    System.out.println("\n✈️  Thank you for using Flight Booking System! Safe travels! ✈️");
                    running = false;
                    break;
                default:
                    System.out.println("\n❌ Invalid choice! Please try again.");
            }
        }
        scanner.close();
    }

    private static void displayWelcomeBanner() {
        System.out.println("\n╔══════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                                      ║");
        System.out.println("║          ✈️   FLIGHT BOOKING SYSTEM   ✈️                             ║");
        System.out.println("║                                                                      ║");
        System.out.println("║              Java Development Internship 2026                        ║");
        System.out.println("║           Book Your Flight - Anytime, Anywhere!                      ║");
        System.out.println("║                                                                      ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════════╝");
    }

    private static void displayMainMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                        MAIN MENU                               ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║  1. View All Flights                                           ║");
        System.out.println("║  2. Search Flights                                             ║");
        System.out.println("║  3. Book a Flight                                              ║");
        System.out.println("║  4. View All Bookings                                          ║");
        System.out.println("║  5. View Booking Details                                       ║");
        System.out.println("║  6. Exit                                                       ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        System.out.print("\nEnter your choice: ");
    }

    private static void viewAllFlights() {
        flightService.displayAllFlights();
    }

    private static void searchFlights() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                       SEARCH FLIGHTS                           ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        
        System.out.print("\nEnter origin city: ");
        String origin = scanner.nextLine();
        
        System.out.print("Enter destination city: ");
        String destination = scanner.nextLine();

        List<Flight> searchResults = flightService.searchFlights(origin, destination);
        
        if (searchResults.isEmpty()) {
            System.out.println("\n❌ No flights found for the given route!");
        } else {
            System.out.println("\n✅ Found " + searchResults.size() + " flight(s):");
            System.out.println("──────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            for (Flight flight : searchResults) {
                System.out.println("  " + flight.toString());
            }
        }
    }

    private static void bookFlight() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                        BOOK FLIGHT                             ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");

        // Step 1: Select Flight
        flightService.displayAllFlights();
        System.out.print("\nEnter flight number: ");
        String flightNumber = scanner.nextLine();

        Flight selectedFlight = flightService.getFlightByNumber(flightNumber);
        if (selectedFlight == null) {
            System.out.println("❌ Flight not found!");
            return;
        }

        // Step 2: View and Select Seat
        displaySeats(selectedFlight);
        System.out.print("\nEnter seat number (e.g., 1A, 5C): ");
        String seatNumber = scanner.nextLine();

        Seat selectedSeat = selectedFlight.getSeatByNumber(seatNumber);
        if (selectedSeat == null) {
            System.out.println("❌ Invalid seat number!");
            return;
        }
        if (selectedSeat.isBooked()) {
            System.out.println("❌ This seat is already booked! Please choose another seat.");
            return;
        }

        // Step 3: Passenger Information
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                   PASSENGER INFORMATION                        ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();
        
        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Phone Number: ");
        String phoneNumber = scanner.nextLine();
        
        System.out.print("Passport Number: ");
        String passportNumber = scanner.nextLine();

        Passenger passenger = new Passenger(firstName, lastName, email, phoneNumber, passportNumber);

        // Step 4: Create Booking
        Booking booking = bookingService.createBooking(passenger, selectedFlight, selectedSeat);
        if (booking == null) {
            return;
        }

        System.out.println("\n✅ Booking created successfully!");
        System.out.println("Booking ID: " + booking.getBookingId());

        // Step 5: Payment
        paymentService.displayPaymentMethods();
        System.out.print("\nSelect payment method (credit/debit/upi/netbanking): ");
        String paymentMethod = scanner.nextLine();

        boolean paymentSuccess = paymentService.processPayment(booking, paymentMethod, scanner);
        
        if (paymentSuccess) {
            bookingService.confirmBooking(booking.getBookingId(), paymentMethod);
            System.out.println(booking.getBookingDetails());
            System.out.println("\n🎉 Congratulations! Your flight is booked successfully!");
        } else {
            System.out.println("\n❌ Payment failed! Booking cancelled.");
        }
    }

    private static void displaySeats(Flight flight) {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                       SEAT SELECTION                           ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║  Legend: ✓ = Available  |  ✗ = Booked                         ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");

        System.out.println("\n--- BUSINESS CLASS ---");
        System.out.println("     A    B         C    D");
        for (int row = 1; row <= 3; row++) {
            System.out.print(row + "  ");
            for (char seatLetter : new char[]{'A', 'B', 'C', 'D'}) {
                Seat seat = flight.getSeatByNumber(row + "" + seatLetter);
                if (seat != null) {
                    System.out.print(" [" + (seat.isBooked() ? "✗" : "✓") + "] ");
                    if (seatLetter == 'B') System.out.print("   ");
                }
            }
            System.out.println();
        }

        System.out.println("\n--- ECONOMY CLASS ---");
        System.out.println("     A    B    C         D    E    F");
        for (int row = 4; row <= 10; row++) {
            System.out.print(row + "  ");
            for (char seatLetter : new char[]{'A', 'B', 'C', 'D', 'E', 'F'}) {
                Seat seat = flight.getSeatByNumber(row + "" + seatLetter);
                if (seat != null) {
                    System.out.print(" [" + (seat.isBooked() ? "✗" : "✓") + "] ");
                    if (seatLetter == 'C') System.out.print("   ");
                }
            }
            System.out.println();
        }

        System.out.println("\n--- AVAILABLE SEATS DETAILS ---");
        System.out.println("Seat   | Class      | Price    | Status");
        System.out.println("─────────────────────────────────────────");
        for (Seat seat : flight.getAvailableSeats()) {
            System.out.println(seat.toString());
        }
    }

    private static void viewBookings() {
        bookingService.displayAllBookings();
    }

    private static void viewBookingDetails() {
        System.out.print("\nEnter Booking ID: ");
        String bookingId = scanner.nextLine();

        Booking booking = bookingService.getBookingById(bookingId);
        if (booking == null) {
            System.out.println("❌ Booking not found!");
        } else {
            System.out.println(booking.getBookingDetails());
        }
    }
}
