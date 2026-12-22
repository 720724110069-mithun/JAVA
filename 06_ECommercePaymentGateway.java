abstract class Payment {
    private final String transactionId;
    protected double amount;

    Payment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    void validateTransaction() {
        if (amount > 0) {
            System.out.println("Transaction " + transactionId + " is valid");
        } else {
            System.out.println("Invalid payment amount");
        }
    }

    abstract void processPayment();
}

class CreditCardPayment extends Payment {
    CreditCardPayment(String id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        validateTransaction();
        System.out.println("Credit card payment processed: " + amount);
    }
}

class UPIPayment extends Payment {
    UPIPayment(String id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        validateTransaction();
        System.out.println("UPI payment processed: " + amount);
    }
}

class NetBankingPayment extends Payment {
    NetBankingPayment(String id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        validateTransaction();
        System.out.println("Net banking payment processed: " + amount);
    }
}

public class ECommercePaymentGateway {
    public static void main(String[] args) {
        Payment p1 = new CreditCardPayment("TXN101", 2500);
        Payment p2 = new UPIPayment("TXN102", 1200);
        Payment p3 = new NetBankingPayment("TXN103", 3500);

        p1.processPayment();
        p2.processPayment();
        p3.processPayment();
    }
}
