package bank;

import java.util.HashMap;
import java.util.Scanner;

public class Bank {

    private HashMap<Integer, Account> accounts;
    private Scanner sc = new Scanner(System.in);

    public Bank(HashMap<Integer, Account> accounts) {
        this.accounts = accounts;
    }

    public HashMap<Integer, Account> getAccounts() {
        return accounts;
    }

    public void start() {

        while (true) {

            System.out.println("\n==========================================");
            System.out.println("      CONSOLE BANKING SYSTEM");
            System.out.println("==========================================");
            System.out.println("1. Create Account");
            System.out.println("2. Display Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit");
            System.out.println("5. Withdraw");
            System.out.println("6. Transfer");
            System.out.println("7. Create Fixed Deposit");
            System.out.println("8. Transactions");
            System.out.println("9. Exit");
            System.out.println("==========================================");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1 -> createAccount();
                case 2 -> displayAll();
                case 3 -> searchAccount();
                case 4 -> deposit();
                case 5 -> withdraw();
                case 6 -> transfer();
                case 7 -> createFixedDeposit();
                case 8 -> showTransactions();
                case 9 -> {
                    System.out.println("Exiting System...");
                    return;
                }
                default -> System.out.println("Invalid Choice");
            }
        }
    }

    // ---------------- CREATE ACCOUNT ----------------
    private void createAccount() {

        sc.nextLine();

        System.out.print("Name : ");
        String name = sc.nextLine();

        System.out.print("Opening Balance : ");
        double bal = sc.nextDouble();

        System.out.println("1-Savings 2-Current");
        int type = sc.nextInt();

        Account acc;

        if (type == 1) acc = new SavingsAccount(name, bal);
        else acc = new CurrentAccount(name, bal);

        accounts.put(acc.getAccountNumber(), acc);

        System.out.println("Account Created: " + acc.getAccountNumber());
    }

    // ---------------- DISPLAY ----------------
    private void displayAll() {

        if (accounts.isEmpty()) {
            System.out.println("No Accounts Found");
            return;
        }

        for (Account a : accounts.values()) {
            a.displayAccount();
        }
    }

    // ---------------- SEARCH ----------------
    private void searchAccount() {

        System.out.print("Account No: ");
        int id = sc.nextInt();

        Account acc = accounts.get(id);

        if (acc == null)
            System.out.println("Account Not Found");
        else
            acc.displayAccount();
    }

    // ---------------- DEPOSIT ----------------
    private void deposit() {

        System.out.print("Account No: ");
        int id = sc.nextInt();

        Account acc = accounts.get(id);

        if (acc == null) {
            System.out.println("Account Not Found");
            return;
        }

        System.out.print("Amount: ");
        double amt = sc.nextDouble();

        acc.deposit(amt);
    }

    // ---------------- WITHDRAW ----------------
    private void withdraw() {

        System.out.print("Account No: ");
        int id = sc.nextInt();

        Account acc = accounts.get(id);

        if (acc == null) {
            System.out.println("Account Not Found");
            return;
        }

        System.out.print("Amount: ");
        double amt = sc.nextDouble();

        acc.withdraw(amt);
    }

    // ---------------- TRANSFER ----------------
    private void transfer() {

        System.out.print("From Account: ");
        int fromId = sc.nextInt();

        System.out.print("To Account: ");
        int toId = sc.nextInt();

        System.out.print("Amount: ");
        double amt = sc.nextDouble();

        Account from = accounts.get(fromId);
        Account to = accounts.get(toId);

        if (from == null || to == null) {
            System.out.println("Account Not Found");
            return;
        }

        from.transferTo(to, amt);
    }

    // ---------------- FIXED DEPOSIT ----------------
    private void createFixedDeposit() {

        System.out.print("Enter Principal: ");
        double principal = sc.nextDouble();

        System.out.print("Enter Interest Rate (%): ");
        double rate = sc.nextDouble();

        System.out.print("Enter Tenure (months): ");
        int months = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Start Date (dd-MM-yyyy): ");
        String date = sc.nextLine();

        FixedDeposit fd = new FixedDeposit(principal, rate, months, date);

        fd.display();
    }

    // ---------------- TRANSACTIONS ----------------
    private void showTransactions() {

        System.out.print("Account No: ");
        int id = sc.nextInt();

        Account acc = accounts.get(id);

        if (acc == null) {
            System.out.println("Account Not Found");
            return;
        }

        acc.printTransactions();
    }
}