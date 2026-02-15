package models;

/**
 * Represents a Passenger
 */
public class Passenger {
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String passportNumber;

    public Passenger(String firstName, String lastName, String email, String phoneNumber, String passportNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.passportNumber = passportNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getPassportNumber() {
        return passportNumber;
    }

    @Override
    public String toString() {
        return String.format("Name: %s %s | Email: %s | Phone: %s | Passport: %s",
                firstName, lastName, email, phoneNumber, passportNumber);
    }
}
