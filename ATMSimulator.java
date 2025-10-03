import java.util.Scanner;

public class ATMSimulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int balance = 5000; // initial balance
        int pin = 1234;     // predefined PIN
        int userPin;

        System.out.print("Enter your ATM PIN: ");
        userPin = sc.nextInt();
        sc.nextLine(); // consume newline after entering PIN

        if (userPin == pin) {
            String choice;
            do {
                System.out.println("\n=== ATM MENU ===");
                System.out.println("1. Check Balance   (or type: check / balance / check balance)");
                System.out.println("2. Deposit Money   (or type: deposit)");
                System.out.println("3. Withdraw Money  (or type: withdraw)");
                System.out.println("4. Exit            (or type: exit)");
                System.out.print("Enter your choice: ");
                choice = sc.nextLine().toLowerCase().trim();

                switch (choice) {
                    case "1":
                    case "check":
                    case "balance":
                    case "check balance":
                        System.out.println("Your Balance: ₹" + balance);
                        break;

                    case "2":
                    case "deposit":
                        System.out.print("Enter amount to deposit: ");
                        int deposit = sc.nextInt();
                        balance += deposit;
                        System.out.println("₹" + deposit + " deposited successfully.");
                        sc.nextLine(); // consume leftover newline
                        break;

                    case "3":
                    case "withdraw":
                        System.out.print("Enter amount to withdraw: ");
                        int withdraw = sc.nextInt();
                        if (withdraw <= balance) {
                            balance -= withdraw;
                            System.out.println("Please collect your cash: ₹" + withdraw);
                        } else {
                            System.out.println("Insufficient Balance!");
                        }
                        sc.nextLine(); // consume leftover newline
                        break;

                    case "4":
                    case "exit":
                        System.out.println("Thank you for using ATM!");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }
            } while (!(choice.equals("4") || choice.equals("exit")));
        } else {
            System.out.println("Incorrect PIN. Access Denied!");
        }

        sc.close();
    }
}
