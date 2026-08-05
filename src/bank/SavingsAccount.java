package bank;

public class SavingsAccount extends Account {

    private static final double MIN_BALANCE = 500.0;

    public SavingsAccount(String name, double balance) {
        super(name, balance);
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid Amount");
            return;
        }

        if (getBalance() - amount < MIN_BALANCE) {
            System.out.println("Minimum balance of 500 required");
            return;
        }

        super.withdraw(amount);
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }
}