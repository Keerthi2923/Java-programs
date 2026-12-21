abstract class BankAccount {
    final int accountNumber;
    double balance;
    static final double MINIMUM_BALANCE = 1000;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount Deposited: " + amount);
        }
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: Rs. " + balance);
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= MINIMUM_BALANCE) {
            balance -= amount;
            System.out.println("Savings Withdrawal Successful");
        } else {
            System.out.println("Minimum Balance Must Be Maintained");
        }
    }
}

class CurrentAccount extends BankAccount {
    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Current Account Withdrawal Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

public class SecureBankingSystem {
    public static void main(String[] args) {
        BankAccount a1 = new SavingsAccount(1001, 10000);
        BankAccount a2 = new CurrentAccount(1002, 5000);

        a1.deposit(2000);
        a1.withdraw(3000);
        a1.displayBalance();

        System.out.println();

        a2.deposit(1000);
        a2.withdraw(4000);
        a2.displayBalance();
    }
}