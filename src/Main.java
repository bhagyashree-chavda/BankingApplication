import java.util.*;

public class Main {
    public static void main(String[] args) {
        Map<String, BankAccount> accounts = new HashMap<>();


        accounts.put("cw123", new CheckingAccount("cw123", 200000000));
        accounts.put("cw127", new SavingsAccount("cw127", 300));
        accounts.put("cw128", new SavingsAccount("cw128", 100));


        accounts.get("cw123").deposit(5000);
        accounts.get("cw127").deposit(500);
        accounts.get("cw128").deposit(50);


        accounts.get("cw123").withdraw(1000);
        accounts.get("cw127").withdraw(400);
        accounts.get("cw128").withdraw(700);


        for (BankAccount acc : accounts.values()) {
            acc.applyInterest();
        }


        System.out.println("\n--- Account Summary ---");
        for (String accNum : accounts.keySet()) {
            BankAccount acc = accounts.get(accNum);
            System.out.printf("Account: %s, Balance: $%.2f%n", accNum, acc.getBalance());
        }
    }
}
