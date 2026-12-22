package Scanner;

import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        String password = "1";
        int maxAttempts = 3;
        int attempts = 0;
        String tries;
        boolean Success = false;


        do {
            attempts++;
            System.out.print("Enter you PIN number: ");
            tries = s.nextLine();

            if (tries.equals(password)) {
                Success = true;
                break;
            }
            System.out.println("Incorrect. Try again. Attempt: " + attempts + " out of " + maxAttempts + ".");
        } while (attempts < maxAttempts);

        if (Success) {
            System.out.println("\nWelcome back to your ATM account.");
        } else {
            System.out.println("Maximum attempts reached. Locking the account for security.");
            s.close();
            return;
        }


        int choices;
        double balance = 15000.00d;
        double cash;
        String name;

        do {

            System.out.println("\nATM Menu options:");
            System.out.println("-------------------");
            System.out.println("Withdraw: 1");
            System.out.println("Deposit: 2");
            System.out.println("Transfer Money: 3");
            System.out.println("Check balance: 4");
            System.out.println("Exit ATM.: 5");

            System.out.print("Please select: ");
            choices = s.nextInt();


            if (choices < 1) {
                System.out.println("Invalid option.");
            }
            if (choices > 5) {
                System.out.println("Invalid option.");
            }
            if (choices == 5) {
                System.out.println("Thanks for Using ATM. Hope to see you again.");
            }

            switch (choices) {
                case 1:
                    System.out.print("How much do you want to Withdraw from your account?: ");
                    cash = s.nextDouble();
                    if (cash >= 1 && cash < balance) {
                        balance = balance - cash;
                        System.out.println("You withdrawn " + cash + " to your bank account. Remaining balance:  " + balance);
                    } else {
                        System.err.println("The value your trying to withdraw is invalid. Balance remains unchanged");
                    }
                    break;
                case 2:
                    System.out.print("How much do you want to Deposit from your account?: ");
                    cash = s.nextDouble();
                    if (cash > 0) {
                        balance = cash + balance;
                        System.out.println("You've Deposited " + cash + " to your bank account. You're new total balance: %.2f%n" + balance);
                    } else {
                        System.err.println("The value your trying to deposit is invalid. Balance remains unchanged");
                    }
                    break;
                case 3:
                    s.nextLine();
                    System.out.print("Transfer to whom?: ");
                    name = s.nextLine();
                    System.out.print("How much do you want to transfer: ");
                    cash = s.nextDouble();
                    if (cash >= 1 && cash < balance) {
                        balance = balance - cash;
                        System.out.println("You've transferred " + cash + " to " + name + ". Remaining balance: %.2f%n" + balance);
                    } else {
                        System.err.println("The value your trying to transfer to another is invalid. Balance remains unchanged");
                    }
                    break;
                case 4:
                    System.out.println("Checking your balance... please wait.");
                    System.out.println("You're current balance is: " + balance + ".\n Thank you for checking in.");
                    break;

                default:
                    System.out.println(" ");
            }
        }
        while (choices != 5);
        s.close();
    }
}

