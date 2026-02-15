package models;

/**
 * Represents a Seat in a Flight
 */
public class Seat {
    private String seatNumber;
    private String seatClass; // Business or Economy
    private double price;
    private boolean isBooked;

    public Seat(String seatNumber, String seatClass, double price) {
        this.seatNumber = seatNumber;
        this.seatClass = seatClass;
        this.price = price;
        this.isBooked = false;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public String getSeatClass() {
        return seatClass;
    }

    public double getPrice() {
        return price;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void bookSeat() {
        this.isBooked = true;
    }

    @Override
    public String toString() {
        return String.format("%-5s | %-10s | $%-8.2f | %s",
                seatNumber, seatClass, price, isBooked ? "Booked" : "Available");
    }
}
