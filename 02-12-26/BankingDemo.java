import java.util.ArrayList;
class Account {
    private String name;
    private double balance;
    private ArrayList<String> log = new ArrayList<>();
    Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }
    private void processTransfer(double amount, Account to,
                                 String remark, boolean notifyBySms) {
        if (to == null || to == this || amount <= 0) {
            System.out.println("Invalid transfer");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance");
            return;
        }
        balance -= amount;
        to.balance += amount;
        String message = name + " transferred Rs. " +
                amount + " to " + to.name +
                " | Remark: " + remark;
        log.add(message);
        to.log.add("Received Rs. " + amount + " from " + name);
        System.out.println(message);
        if (notifyBySms) {
            System.out.println("SMS notification enabled");
        }
    }
    void transfer(double amount, Account to) {
        transfer(amount, to, "Normal Transfer");
    }
    void transfer(double amount, Account to, String remark) {
        processTransfer(amount, to, remark, false);
    }
    void transfer(double amount, Account to, boolean notifyBySms) {
        processTransfer(amount, to, "Bank Transfer", notifyBySms);
    }
    void transfer(Account to, double amount) {
        transfer(amount, to);
    }
    void display() {
        System.out.println(name + " Balance: Rs. " + balance);
    }
    void showLog() {
        System.out.println("Transaction Log of " + name);
        for (String entry : log) {
            System.out.println(entry);
        }
    }
}
public class BankingDemo {
    public static void main(String[] args) {
        Account a1 = new Account("Arun", 10000);
        Account a2 = new Account("Bala", 5000);
        a1.transfer(1000, a2);
        a1.transfer(500, a2, "Fees Payment");
        a1.transfer(200, a2, true);
        a1.transfer(a2, 300);
        System.out.println();
        a1.display();
        a2.display();
        System.out.println();
        a1.showLog();
    }
}
