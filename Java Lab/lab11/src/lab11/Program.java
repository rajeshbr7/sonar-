package lab11;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int balance = 5000;

        System.out.println("Welcome to ATM");
        System.out.println("Available Balance: " + balance);

        System.out.print("Enter amount to withdraw: ");
        int amount = sc.nextInt();

        try {
            if (amount > balance) {
                throw new ArithmeticException("Insufficient Balance!");
            }

            if (amount <= 0) {
                throw new ArithmeticException("Enter a valid amount!");
            }

            balance = balance - amount;

            System.out.println("Withdrawal Successful!");
            System.out.println("Remaining Balance: " + balance);
        }

        catch (ArithmeticException e) {
            System.out.println("Transaction Failed: " + e.getMessage());
        }

        finally {
            System.out.println("Thank you for using ATM!");
            sc.close();
        }
    }
}