package bank;

import java.io.*;
import java.util.HashMap;

public class FileManager {

    private static final String FILE = "data/accounts.dat";
    private static final String TEXT_FILE = "data/accounts.txt";

    public static void save(HashMap<Integer, Account> accounts) {

        try {

            File dir = new File("data");

            if (!dir.exists()) {
                dir.mkdirs();
            }

            // Save Binary File
            ObjectOutputStream out =
                    new ObjectOutputStream(new FileOutputStream(FILE));

            out.writeObject(accounts);
            out.close();

            // Save Readable Text File
            PrintWriter writer =
                    new PrintWriter(new FileWriter(TEXT_FILE));

            writer.println("==============================================");
            writer.println("             ACCOUNT DETAILS");
            writer.println("==============================================");

            for (Account acc : accounts.values()) {

                writer.println("Account Number : " + acc.getAccountNumber());
                writer.println("Account Holder : " + acc.getAccountHolderName());
                writer.println("Account Type   : " + acc.getAccountType());
                writer.println("Balance        : " + acc.getBalance());
                writer.println("----------------------------------------------");
            }

            writer.close();

            System.out.println("Data Saved Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static HashMap<Integer, Account> load() {

        try {

            File file = new File(FILE);

            if (!file.exists()) {
                return new HashMap<>();
            }

            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream(file));

            HashMap<Integer, Account> accounts =
                    (HashMap<Integer, Account>) in.readObject();

            in.close();

            System.out.println("Data Loaded Successfully");

            return accounts;

        } catch (Exception e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }
}