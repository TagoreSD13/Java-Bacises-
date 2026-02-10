package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class BankAdvancedDemo {

    public static void main(String[] args) {

        /*
           1️ if – else (Decision Making)
         */
        int balance = 19000;

        if (balance >= 10000) {
            System.out.println("Account Status: ACTIVE");
        } else {
            System.out.println("Account Status: LOW BALANCE");
        }

        /*
           2️ nswitch (Menu choice)
        */
        int choice = 2;

        switch (choice) {
            case 1:
                System.out.println("Deposit selected");
                break;
            case 2:
                System.out.println("Withdraw selected");
                break;
            case 3:
                System.out.println("Exit");
                break;
            default:
                System.out.println("Invalid choice");
        }

        /*
           3️ Collections
         */

        //  List (monthly deposits)
        List<Integer> deposits = new ArrayList<>();
        deposits.add(5000);
        deposits.add(3000);
        deposits.add(7000);
        deposits.add(4000);

        System.out.println("Deposits List: " + deposits);

        //  Set (unique account IDs)
        Set<Integer> accountIds = new HashSet<>();
        accountIds.add(101);
        accountIds.add(102);
        accountIds.add(101); // duplicate ignored

        System.out.println("Unique Account IDs: " + accountIds);

        //  Map (Account No → Customer Name)
        Map<Integer, String> accounts = new HashMap<>();
        accounts.put(1, "Tony");
        accounts.put(2, "Raj");

        System.out.println("Accounts Map: " + accounts);

        /*
           4️ Exception Handling
         */
        try {
            int result = 10 / 0; // error
        } catch (ArithmeticException e) {
            System.out.println("Exception handled: Cannot divide by zero");
        } finally {
            System.out.println("Transaction completed");
        }

        /*
           5️ File Handling (Write)
         */
        try {
            FileWriter fw = new FileWriter("bank_log.txt");
            fw.write("Customer: Tony\nBalance: " + balance);
            fw.close();
            System.out.println("Bank log written to file");
        } catch (IOException e) {
            System.out.println("File error occurred");
        }

        /*
           6️ Multithreading (Basic)
*/
        Thread t1 = new Thread(() -> {
            System.out.println("Transaction thread running");
        });
        t1.start();

        /*
           7️ Java 8 – Stream API
       */
        List<Integer> highDeposits = deposits.stream()
                .filter(d -> d > 4000)
                .collect(Collectors.toList());

        System.out.println("Deposits > 4000: " + highDeposits);
    }
}
