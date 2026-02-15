package services;

import models.Booking;
import java.util.Scanner;

/**
 * Service class for processing payments
 */
public class PaymentService {

    public boolean processPayment(Booking booking, String paymentMethod, Scanner scanner) {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                      PAYMENT PROCESSING                        ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.printf("║ Total Amount to Pay: $%-37.2f ║\n", booking.getTotalAmount());
        System.out.println("╚════════════════════════════════════════════════════════════════╝");

        switch (paymentMethod.toLowerCase()) {
            case "credit":
            case "debit":
                return processCreditDebitCard(scanner, booking.getTotalAmount());
            case "upi":
                return processUPI(scanner, booking.getTotalAmount());
            case "netbanking":
                return processNetBanking(scanner, booking.getTotalAmount());
            default:
                System.out.println("Invalid payment method!");
                return false;
        }
    }

    private boolean processCreditDebitCard(Scanner scanner, double amount) {
        System.out.println("\n--- Credit/Debit Card Payment ---");
        System.out.print("Enter Card Number (16 digits): ");
        String cardNumber = scanner.nextLine();
        
        if (cardNumber.length() != 16 || !cardNumber.matches("\\d+")) {
            System.out.println("❌ Invalid card number!");
            return false;
        }

        System.out.print("Enter Card Holder Name: ");
        String cardHolder = scanner.nextLine();

        System.out.print("Enter Expiry Date (MM/YY): ");
        String expiry = scanner.nextLine();

        System.out.print("Enter CVV (3 digits): ");
        String cvv = scanner.nextLine();

        if (cvv.length() != 3 || !cvv.matches("\\d+")) {
            System.out.println("❌ Invalid CVV!");
            return false;
        }

        // Simulate payment processing
        System.out.println("\n🔄 Processing payment...");
        simulateProcessing();
        System.out.println("✅ Payment of $" + amount + " successful!");
        System.out.println("Transaction ID: TXN" + System.currentTimeMillis());
        return true;
    }

    private boolean processUPI(Scanner scanner, double amount) {
        System.out.println("\n--- UPI Payment ---");
        System.out.print("Enter UPI ID (e.g., user@bank): ");
        String upiId = scanner.nextLine();

        if (!upiId.contains("@")) {
            System.out.println("❌ Invalid UPI ID!");
            return false;
        }

        System.out.println("\n🔄 Sending payment request to " + upiId + "...");
        simulateProcessing();
        System.out.println("✅ Payment of $" + amount + " successful via UPI!");
        System.out.println("UPI Transaction ID: UPI" + System.currentTimeMillis());
        return true;
    }

    private boolean processNetBanking(Scanner scanner, double amount) {
        System.out.println("\n--- Net Banking Payment ---");
        System.out.println("Select your bank:");
        System.out.println("1. State Bank of India");
        System.out.println("2. HDFC Bank");
        System.out.println("3. ICICI Bank");
        System.out.println("4. Axis Bank");
        System.out.print("Enter choice (1-4): ");
        
        String choice = scanner.nextLine();
        if (!choice.matches("[1-4]")) {
            System.out.println("❌ Invalid bank selection!");
            return false;
        }

        System.out.print("Enter Customer ID: ");
        String customerId = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        System.out.println("\n🔄 Redirecting to bank portal...");
        simulateProcessing();
        System.out.println("✅ Payment of $" + amount + " successful via Net Banking!");
        System.out.println("Bank Transaction ID: BANK" + System.currentTimeMillis());
        return true;
    }

    private void simulateProcessing() {
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(500);
                System.out.print(".");
            }
            System.out.println();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void displayPaymentMethods() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                    PAYMENT METHODS                             ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Credit Card                                                ║");
        System.out.println("║  2. Debit Card                                                 ║");
        System.out.println("║  3. UPI Payment                                                ║");
        System.out.println("║  4. Net Banking                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
    }
}
