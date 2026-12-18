
class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount)
            throws java.io.IOException {
        return balance;
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int no, double bal) {
        super(no, bal);
    }

    @Override
    public double withdraw(double amount) {
        if (balance - amount >= 5000) {
            balance -= amount;
            return balance;
        } else {
            System.out.println("Minimum balance of 5000 must be maintained.");
            return balance;
        }
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int no, double bal) {
        super(no, bal);
    }

    @Override
    public double withdraw(double amount) {
        if (balance - amount >= -50000) {
            balance -= amount;
            return balance;
        } else {
            System.out.println("Overdraft limit exceeded.");
            return balance;
        }
    }
}

class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int no, double bal) {
        super(no, bal);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= balance + 2000) {
            balance -= amount;
            return balance;
        } else {
            System.out.println("Withdrawal limit exceeded.");
            return balance;
        }
    }
}

public class BankingSystem {
    public static void main(String[] args)
            throws java.io.IOException {

        BankAccount b;

        b = new SavingsAccount(101, 20000);
        System.out.println("Savings Balance: " + b.withdraw(10000));

        b = new CurrentAccount(102, 10000);
        System.out.println("Current Balance: " + b.withdraw(30000));

        b = new SeniorCitizenAccount(103, 15000);
        System.out.println("Senior Citizen Balance: "
                + b.withdraw(16000));
    }
}
