import java.util.*;

abstract class Payment {

    public abstract void processPayment(double amt);

    public void printReceipt(double amt) {
        System.out.println("Payment of " + amt + " processed successfully.");
    }
}

class CreditCard extends Payment {
    public void processPayment(double amt) {
        System.out.println("Paid " + amt + " through Credit Card");
    }
}

class UpiPayment extends Payment {
    public void processPayment(double amt) {
        System.out.println("Paid " + amt + " through UPI");
    }
}

public class Main {
    public static void main(String[] args) {
        Payment p1 = new CreditCard();
        p1.processPayment(5000);
        p1.printReceipt(5000);

        Payment p2 = new UpiPayment();
        p2.processPayment(2000);
        p2.printReceipt(2000);
    }
}