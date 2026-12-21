abstract class Payment {
    final String transactionId;
    double amount;

    Payment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    void validateTransaction() {
        if (amount > 0) {
            System.out.println("Transaction Validated");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    abstract void processPayment();
}

class CreditCard extends Payment {
    CreditCard(String id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        validateTransaction();
        if (amount > 0) {
            System.out.println("Credit Card Payment Processed");
        }
    }
}

class UPI extends Payment {
    UPI(String id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        validateTransaction();
        if (amount > 0) {
            System.out.println("UPI Payment Processed");
        }
    }
}

class NetBanking extends Payment {
    NetBanking(String id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        validateTransaction();
        if (amount > 0) {
            System.out.println("Net Banking Payment Processed");
        }
    }
}

public class ECommercePaymentGateway {
    public static void main(String[] args) {
        Payment p1 = new CreditCard("TXN101", 5000);
        Payment p2 = new UPI("TXN102", 2000);
        Payment p3 = new NetBanking("TXN103", 3000);

        System.out.println("Transaction ID: " + p1.transactionId);
        p1.processPayment();

        System.out.println();

        System.out.println("Transaction ID: " + p2.transactionId);
        p2.processPayment();

        System.out.println();

        System.out.println("Transaction ID: " + p3.transactionId);
        p3.processPayment();
    }
}