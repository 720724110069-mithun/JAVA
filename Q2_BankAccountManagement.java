class BankAccount {
    int accountNumber;
    double balance;
    static double annualInterestRate = 6.0;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    static void setInterestRate(double rate) {
        annualInterestRate = rate;
    }

    static double calculateInterest(double balance) {
        return balance * annualInterestRate / 100;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " + calculateInterest(balance));
    }
}

public class Q2_BankAccountManagement {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(1001, 10000);
        BankAccount a2 = new BankAccount(1002, 20000);

        System.out.println("Interest rate: " + BankAccount.annualInterestRate + "%");
        a1.display();
        a2.display();

        BankAccount.setInterestRate(8.0);

        System.out.println("Revised interest rate: " + BankAccount.annualInterestRate + "%");
        a1.display();
        a2.display();
    }
}
