// calcu;lator using Switch case
import java.util.Scanner;

public class CalculatorNum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1, num2, results;

        System.out.print("Enter your Choice (add, subtract, multiply, divide): ");
        String choice = scanner.nextLine();

        System.out.print("Enter Two Numbers: ");
        num1 = scanner.nextInt();
        num2 = scanner.nextInt();

        // Switch case 
        switch (choice.toLowerCase()) {
            case "add":
                
                System.out.println("Addition: " + (num1 + num2);
                break;
            case "subtract":
                results = num1 - num2;
                System.out.println("Subtraction: " + results);
                break;
            case "multiply":
                results = num1 * num2;
                System.out.println("Multiplication: " + results);
                break;
            case "modulo":
                if (num2 != 0) {
                    results = num1 % num2;
                    System.out.println("Remainder is " + results);
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;
            case "divide":
                if (num2 != 0) {
                    results = num1 / num2;
                    System.out.println("Division: " + results);
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;
            default:
                System.out.println("Invalid choice. Please enter add, subtract, multiply, or divide.");
                break;
        }

        scanner.close();
    }
}
