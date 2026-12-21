public class Q2 {
    static class BankAccount {
        String accountNumber; double balance;
        BankAccount(String accountNumber, double balance) {
            this.accountNumber = accountNumber; this.balance = balance;
        }
        public double withdraw(double amount) {
            if (amount > 0 && amount <= balance) balance -= amount;
            else System.out.println("Withdrawal rejected: insufficient balance or invalid amount");
            return balance;
        }
    }

    static class SavingsAccount extends BankAccount {
        SavingsAccount(String no, double balance) { super(no, balance); }
        @Override public double withdraw(double amount) {
            if (amount > 0 && balance - amount >= 5000) balance -= amount;
            else System.out.println("Minimum balance of Rs. 5000 must be maintained");
            return balance;
        }
    }

    static class CurrentAccount extends BankAccount {
        CurrentAccount(String no, double balance) { super(no, balance); }
        @Override public double withdraw(double amount) {
            if (amount > 0 && amount <= balance + 50000) balance -= amount;
            else System.out.println("Overdraft limit of Rs. 50000 exceeded");
            return balance;
        }
    }

    static class SeniorCitizenAccount extends BankAccount {
        SeniorCitizenAccount(String no, double balance) { super(no, balance); }
        @Override public double withdraw(double amount) {
            if (amount > 0 && amount <= balance + 2000) balance -= amount;
            else System.out.println("Additional withdrawal limit exceeded");
            return balance;
        }
    }

    public static void main(String[] args) {
        BankAccount account;
        account = new SavingsAccount("S101", 20000);
        System.out.println("Savings Balance: " + account.withdraw(10000));
        account = new CurrentAccount("C102", 20000);
        System.out.println("Current Balance: " + account.withdraw(60000));
        account = new SeniorCitizenAccount("SC103", 10000);
        System.out.println("Senior Citizen Balance: " + account.withdraw(11000));
    }
}