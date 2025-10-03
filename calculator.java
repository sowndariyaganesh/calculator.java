import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input two numbers
        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        // Show menu
        System.out.println("Choose operation: ");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        int choice = sc.nextInt();
        int result;

        // Switch-case for operations
        switch (choice) {
            case 1:
                result = a + b;
                System.out.println("Sum = " + result);
                break;
            case 2:
                result = a - b;
                System.out.println("Difference = " + result);
                break;
            case 3:
                result = a * b;
                System.out.println("Product = " + result);
                break;
            case 4:
                if (b != 0) {
                    result = a / b;
                    System.out.println("Quotient = " + result);
                } else {
                    System.out.println("Division by zero is not allowed!");
                }
                break;
            default:
                System.out.println("Invalid Operation!");
        }

        sc.close();
    }
}
