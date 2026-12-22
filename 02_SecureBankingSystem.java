abstract class BankAccount {
    private final long accountNumber;
    protected double balance;
    static final double MINIMUM_BALANCE = 1000;

    BankAccount(long accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful");
        } else {
            System.out.println("Enter a valid amount");
        }
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(long number, double balance) {
        super(number, balance);
    }

    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= MINIMUM_BALANCE) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Minimum balance must be maintained");
        }
    }
}

class CurrentAccount extends BankAccount {
    CurrentAccount(long number, double balance) {
        super(number, balance);
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Insufficient balance or invalid amount");
        }
    }
}

public class SecureBankingSystem {
    public static void main(String[] args) {
        BankAccount savings = new SavingsAccount(123456, 10000);
        BankAccount current = new CurrentAccount(789012, 5000);

        savings.deposit(2000);
        savings.withdraw(3000);
        savings.displayBalance();

        System.out.println();

        current.deposit(1000);
        current.withdraw(2500);
        current.displayBalance();
    }
}
