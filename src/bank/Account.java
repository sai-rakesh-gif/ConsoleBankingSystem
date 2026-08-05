package bank;

import java.io.Serializable;
import java.util.ArrayList;

public class Account implements Serializable {

    private static final long serialVersionUID = 1L;
    private static int nextAccountNumber = 1001;

    protected int accountNumber;
    protected String accountHolderName;
    protected double balance;

    protected ArrayList<Transaction> transactions = new ArrayList<>();

    public Account(String accountHolderName, double openingBalance) {
        this.accountNumber = nextAccountNumber++;
        this.accountHolderName = accountHolderName;
        this.balance = openingBalance;

        transactions.add(new Transaction("OPEN", openingBalance, balance));
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    // NEW GETTER
    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid Amount");
            return;
        }

        balance += amount;

        transactions.add(new Transaction(
                "DEPOSIT",
                amount,
                balance
        ));

        System.out.println("Deposit Successful. Balance: " + balance);
    }

    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid Amount");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient Balance");
            return;
        }

        balance -= amount;

        transactions.add(new Transaction(
                "WITHDRAW",
                amount,
                balance
        ));

        System.out.println("Withdraw Successful. Balance: " + balance);
    }

    public void transferTo(Account target, double amount) {

        if (target == null) {
            System.out.println("Account Not Found");
            return;
        }

        if (amount <= 0) {
            System.out.println("Invalid Amount");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient Balance");
            return;
        }

        balance -= amount;
        target.balance += amount;

        transactions.add(new Transaction(
                "TRANSFER OUT -> " + target.getAccountNumber(),
                amount,
                balance
        ));

        target.transactions.add(new Transaction(
                "TRANSFER IN <- " + accountNumber,
                amount,
                target.balance
        ));

        System.out.println("Transfer Successful");
    }

    public void printTransactions() {

        for (Transaction t : transactions) {
            t.print();
        }
    }

    public String getAccountType() {
        return "General";
    }

    public void displayAccount() {

        System.out.println("==========================================");
        System.out.println("Account No : " + accountNumber);
        System.out.println("Name       : " + accountHolderName);
        System.out.println("Type       : " + getAccountType());
        System.out.println("Balance    : " + balance);
        System.out.println("==========================================");
    }
}