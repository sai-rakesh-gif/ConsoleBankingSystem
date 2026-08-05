package bank;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Transaction implements Serializable {

    private static int counter = 1000;

    private String id;
    private String type;
    private double amount;
    private double balanceAfter;
    private LocalDateTime time;

    public Transaction(String type, double amount, double balanceAfter) {
        this.id = "TXN" + (++counter);
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.time = LocalDateTime.now();
    }

    public void print() {
        System.out.println("==========================================");
        System.out.println("ID      : " + id);
        System.out.println("Type    : " + type);
        System.out.println("Amount  : " + amount);
        System.out.println("Balance : " + balanceAfter);
        System.out.println("Time    : " + time);
        System.out.println("==========================================");
    }
}