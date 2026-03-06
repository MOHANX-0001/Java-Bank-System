import java.util.Scanner;

public class BankingApp {

    public static void main(String[] args) {

        BankService service = new BankService();
        service.loadAccounts();

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== Java Bank System =====");
        System.out.println("1. User Login");
        System.out.println("2. Admin Login");
        System.out.print("Choose option: ");
        int loginChoice = scanner.nextInt();
        scanner.nextLine();

        // ================= ADMIN LOGIN =================
        if (loginChoice == 2) {

            System.out.print("Enter Admin Username: ");
            String user = scanner.nextLine();

            System.out.print("Enter Admin Password: ");
            String pass = scanner.nextLine();

            if (user.equals("admin") && pass.equals("admin123")) {

                int adminChoice;

                do {
                    System.out.println("\n--- Admin Panel ---");
                    System.out.println("1. View All Accounts");
                    System.out.println("2. View Total Bank Balance");
                    System.out.println("3. Add New Account");
                    System.out.println("4. Delete Account");
                    System.out.println("5. Apply Interest");
                    System.out.println("6. Exit");
                    System.out.print("Choose option: ");

                    adminChoice = scanner.nextInt();
                    scanner.nextLine();

                    switch (adminChoice) {

                        case 1:
                            service.viewAllAccounts();
                            break;

                        case 2:
                            service.showTotalBalance();
                            break;

                        case 3:
                            System.out.print("Enter Account Number: ");
                            String acc = scanner.nextLine();

                            System.out.print("Enter Name: ");
                            String name = scanner.nextLine();

                            System.out.print("Enter Password: ");
                            String password = scanner.nextLine();

                            System.out.print("Enter Initial Balance: ");
                            double bal = scanner.nextDouble();
                            scanner.nextLine();

                            service.addAccount(acc, name, password, bal);
                            break;

                        case 4:
                            System.out.print("Enter Account Number to Delete: ");
                            String del = scanner.nextLine();
                            service.deleteAccount(del);
                            break;

                        case 5:
                            System.out.print("Enter Interest Rate (%): ");
                            double rate = scanner.nextDouble();
                            scanner.nextLine();
                            service.applyInterest(rate);
                            break;

                        case 6:
                            System.out.println("Exiting Admin Panel...");
                            break;

                        default:
                            System.out.println("Invalid option.");
                    }

                } while (adminChoice != 6);

            } else {
                System.out.println("Invalid Admin Credentials.");
            }
        }

        // ================= USER LOGIN =================
        else if (loginChoice == 1) {

            BankAccount loggedIn = null;
            int attempts = 0;

            while (attempts < 3 && loggedIn == null) {

                System.out.print("Enter Account Number: ");
                String accNum = scanner.nextLine();

                System.out.print("Enter Password: ");
                String pass = scanner.nextLine();

                loggedIn = service.findAccount(accNum, pass);

                if (loggedIn == null) {
                    attempts++;
                    System.out.println("Invalid credentials. Attempts left: "
                            + (3 - attempts));
                }
            }

            if (loggedIn == null) {
                System.out.println("Account locked.");
                return;
            }

            int choice;

            do {
                System.out.println("\n1. Withdraw");
                System.out.println("2. Deposit");
                System.out.println("3. View Transactions");
                System.out.println("4. Exit");
                System.out.print("Choose option: ");

                choice = scanner.nextInt();

                try {
                    switch (choice) {

                        case 1:
                            System.out.print("Enter amount: ");
                            double w = scanner.nextDouble();
                            loggedIn.withdraw(w);
                            service.saveAccounts();
                            break;

                        case 2:
                            System.out.print("Enter amount: ");
                            double d = scanner.nextDouble();
                            loggedIn.deposit(d);
                            service.saveAccounts();
                            break;

                        case 3:
                            loggedIn.showTransactions();
                            break;

                        case 4:
                            System.out.println("Goodbye!");
                            break;

                        default:
                            System.out.println("Invalid choice.");
                    }

                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }

            } while (choice != 4);
        }

        scanner.close();
    }
}