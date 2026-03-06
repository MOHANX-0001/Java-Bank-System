import java.util.*;

public class BankAccount {

    String accountNumber;
    String holderName;
    String password;
    double balance;

    double dailyLimit = 10000;
    double withdrawnToday;

    List<String> transactions = new ArrayList<>();

    public BankAccount(String acc, String name, String pass,
                        double bal, double withdrawn) {
        accountNumber = acc;
        holderName = name;
        password = pass;
        balance = bal;
        withdrawnToday = withdrawn;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }
        balance += amount;
        transactions.add("Deposited Rs " + amount);
        System.out.println("Deposited Rs " + amount);
    }

    public void withdraw(double amount) throws Exception {

        if (amount > balance) {
            throw new Exception("Insufficient balance.");
        }

        if (withdrawnToday + amount > dailyLimit) {
            throw new Exception(
                "Daily limit exceeded. Remaining: Rs "
                + (dailyLimit - withdrawnToday)
            );
        }

        balance -= amount;
        withdrawnToday += amount;

        transactions.add("Withdrawn Rs " + amount);
        System.out.println("Withdrawn Rs " + amount);
    }

    public void addInterest(double rate) {
        double interest = balance * (rate / 100);
        balance += interest;
        transactions.add("Interest Added Rs " + interest);
    }

    public void showTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (String t : transactions) {
                System.out.println(t);
            }
        }
    }
}