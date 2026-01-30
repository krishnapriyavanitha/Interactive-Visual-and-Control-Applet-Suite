// File Name: SecureECommerceCheckout.java

// Custom Exception: Insufficient Funds
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

// Custom Exception: Negative Amount
class NegativeAmountException extends Exception {
    public NegativeAmountException(String message) {
        super(message);
    }
}

// Simulated Database Connection Class
class DatabaseConnection {

    public void open() {
        System.out.println("Database connection opened.");
    }

    public void close() {
        System.out.println("Database connection closed safely.");
    }
}

// Checkout Service containing business logic
class CheckoutService {

    public void processPayment(double balance, double cartTotal)
            throws InsufficientFundsException, NegativeAmountException {

        if (cartTotal < 0) {
            throw new NegativeAmountException("Entered amount cannot be negative.");
        }

        if (cartTotal > balance) {
            throw new InsufficientFundsException("Insufficient balance to complete the purchase.");
        }

        System.out.println("Payment successful!");
        System.out.println("Order has been placed successfully.");
    }
}

// Main Class
public class SecureECommerceCheckout {

    public static void main(String[] args) {

        double userBalance = 1000.0;
        double cartTotal = 1200.0;   // Change to -500 to test NegativeAmountException

        DatabaseConnection db = null;
        CheckoutService checkout = new CheckoutService();

        try {
            // Open database connection
            db = new DatabaseConnection();
            db.open();

            // Attempt payment
            checkout.processPayment(userBalance, cartTotal);

        } catch (NegativeAmountException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Please enter a valid amount.");

        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Please add funds or reduce cart value.");

        } catch (Exception e) {
            System.out.println("Unexpected error occurred.");
            System.out.println("Please try again later.");

        } finally {
            // Always executed
            if (db != null) {
                db.close();
            }
            System.out.println("Thank you for shopping with us!");
        }
    }
}
