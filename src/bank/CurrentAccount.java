package bank;

public class CurrentAccount extends Account {

    public CurrentAccount(String name, double balance) {
        super(name, balance);
    }

    @Override
    public String getAccountType() {
        return "Current";
    }
}