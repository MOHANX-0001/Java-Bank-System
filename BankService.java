import java.util.*;
import java.io.*;

public class BankService {

    private List<BankAccount> accounts = new ArrayList<>();

    // Load accounts from file
    public void loadAccounts() {
        try (Scanner fileScanner = new Scanner(new File("users.txt"))) {

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] data = line.split(",");

                accounts.add(new BankAccount(
                        data[0],
                        data[1],
                        data[2],
                        Double.parseDouble(data[3]),
                        Double.parseDouble(data[4])
                ));
            }

        } catch (Exception e) {
            System.out.println("Error loading file.");
        }
    }

    // Save accounts to file
    public void saveAccounts() {
        try (PrintWriter writer = new PrintWriter("users.txt")) {

            for (BankAccount acc : accounts) {
                writer.println(
                        acc.accountNumber + "," +
                        acc.holderName + "," +
                        acc.password + "," +
                        acc.balance + "," +
                        acc.withdrawnToday
                );
            }

        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }

    // Find account for login
        public BankAccount findAccount(String accNum, String pass) {
        String hashedInput = PasswordUtil.hashPassword(pass);
        for (BankAccount acc : accounts) {
        if (acc.accountNumber.equals(accNum) &&
            acc.password.equals(hashedInput)) {
            return acc;
            }
        }
        return null;
    }

    // View all accounts (admin)
    public void viewAllAccounts() {
        for (BankAccount acc : accounts) {
            System.out.println(
                    acc.accountNumber + " | " +
                    acc.holderName + " | Rs " +
                    acc.balance + " | WithdrawnToday: " +
                    acc.withdrawnToday
            );
        }
    }

    // Add new account
    public void addAccount(String accNum, String name,
                            String pass, double balance) {

        String hashed = PasswordUtil.hashPassword(pass);
        accounts.add(new BankAccount(accNum, name, hashed, balance, 0));

        saveAccounts();
        System.out.println("Account Created Successfully!");
    }

    // Delete account
    public void deleteAccount(String accNum) {

        accounts.removeIf(acc ->
                acc.accountNumber.equals(accNum));

        saveAccounts();
        System.out.println("Account Deleted (if existed).");
    }

    // Apply interest to all
    public void applyInterest(double rate) {

        for (BankAccount acc : accounts) {
            acc.addInterest(rate);
        }

        saveAccounts();
        System.out.println("Interest Applied!");
    }

    // Get total bank balance
    public void showTotalBalance() {
        double total = 0;

        for (BankAccount acc : accounts) {
            total += acc.balance;
        }

        System.out.println("Total Bank Balance: Rs " + total);
    }
}