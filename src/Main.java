import bank.Bank;
import bank.FileManager;

import java.util.HashMap;

public class Main {

    public static void main(String[] args) {

        HashMap<Integer, bank.Account> accounts = FileManager.load();

        Bank bank = new Bank(accounts);

        bank.start();

        FileManager.save(bank.getAccounts());
    }
}