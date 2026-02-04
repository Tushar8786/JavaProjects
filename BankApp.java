import java.util.Scanner;

public class BankApp {

    static int balance = 1000;

    static void deposit(int amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    static void withdraw(int amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Balance: " + balance);
                    break;
                case 2:
                    System.out.print("Enter amount: ");
                    deposit(sc.nextInt());
                    break;
                case 3:
                    System.out.print("Enter amount: ");
                    withdraw(sc.nextInt());
                    break;
            }
        } while (choice != 4);
    }
}