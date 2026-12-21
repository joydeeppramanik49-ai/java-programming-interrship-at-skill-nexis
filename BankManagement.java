import java.util.Scanner;

public class BankManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 0.0;
        int choice=0;

        System.out.println("================================");
        System.out.println("    WELCOME TO BANK MANAGEMENT");
        System.out.println("================================");

        do {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number from 1 to 4.");
                sc.next();
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter deposit amount: ");

                    if (!sc.hasNextDouble()) {
                        System.out.println("Invalid amount!");
                        sc.next();
                        break;
                    }

                    double deposit = sc.nextDouble();

                    if (!Double.isFinite(deposit) || deposit <= 0) {
                        System.out.println("Enter a valid positive amount.");
                    }
                    else if (!Double.isFinite(balance + deposit)) {
                        System.out.println("Amount is too large.");
                    }
                    else {
                        balance = balance + deposit;

                        System.out.println("Deposit Successful!");
                        System.out.printf("Current Balance: Rs. %.2f%n", balance);
                    }
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: ");

                    if (!sc.hasNextDouble()) {
                        System.out.println("Invalid amount!");
                        sc.next();
                        break;
                    }

                    double withdraw = sc.nextDouble();

                    if (!Double.isFinite(withdraw) || withdraw <= 0) {
                        System.out.println("Enter a valid positive amount.");
                    }
                    else if (withdraw > balance) {
                        System.out.println("Insufficient Balance!");
                    }
                    else {
                        balance = balance - withdraw;

                        System.out.println("Withdrawal Successful!");
                        System.out.printf("Remaining Balance: Rs. %.2f%n", balance);
                    }
                    break;

                case 3:
                    System.out.println("===== ACCOUNT BALANCE =====");
                    System.out.printf("Available Balance: Rs. %.2f%n", balance);
                    break;

                case 4:
                    System.out.println("Thank you for using Bank Management!");
                    System.out.println("Have a great day!");
                    break;

                default:
                    System.out.println("Invalid choice! Select 1 to 4.");
            }

        } while (choice != 4);

    
    }
}