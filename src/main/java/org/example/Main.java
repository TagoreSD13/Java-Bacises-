package org.example;

public class Main {

    public static void main(String[] args) {

        // 1️⃣ Variables & Data Types
        String customerName = "Tony";
        int age = 22;
        boolean isAccountActive = true;

        // 2️⃣ Array (monthly deposits)
        int[] deposits = {5000, 3000, 7000, 4000};

        // 3️⃣ Method call
        int totalBalance = calculateTotal(deposits);
        double averageDeposit = (double) totalBalance / deposits.length;

        // 4️⃣ if / else
        String accountStatus;
        char accountType;

        if (totalBalance >= 10000) {
            accountStatus = "Active";
        } else {
            accountStatus = "Low Balance";
        }

        // 5️⃣ Conditions
        if (averageDeposit >= 6000) {
            accountType = 'P';
        } else if (averageDeposit >= 4000) {
            accountType = 'G';
        } else if (averageDeposit >= 2000) {
            accountType = 'S';
        } else {
            accountType = 'B';
        }

        // 6️⃣ Output
        System.out.println("Customer Name: " + customerName.toUpperCase());
        System.out.println("Age: " + age);
        System.out.println("Account Active: " + isAccountActive);

        // 7️⃣ Loop
        System.out.println("Monthly Deposits:");
        for (int i = 0; i < deposits.length; i++) {
            System.out.println("Month " + (i + 1) + ": ₹" + deposits[i]);
        }

        System.out.println("Total Balance: ₹" + totalBalance);
        System.out.println("Average Monthly Deposit: ₹" + averageDeposit);
        System.out.println("Account Status: " + accountStatus);

        // 8️⃣ switch
        printAccountType(accountType);
    }

    // ✅ Method MUST be outside main()
    public static int calculateTotal(int[] amounts) {
        int sum = 0;
        for (int amount : amounts) {
            sum += amount;
        }
        return sum;
    }

    // ✅ switch method
    public static void printAccountType(char type) {
        switch (type) {
            case 'P':
                System.out.println("Account Type: PREMIUM");
                break;
            case 'G':
                System.out.println("Account Type: GOLD");
                break;
            case 'S':
                System.out.println("Account Type: SILVER");
                break;
            default:
                System.out.println("Account Type: BASIC");
        }
    }
}
