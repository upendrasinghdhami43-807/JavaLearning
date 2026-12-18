import java.util.Scanner;

public class CurrecyConverter {
	public static void main(String[] args) {
		// Example rates: 1 USD = 133 NRP, 1 USD = 83 INR.
		
		final double INR_PER_USD = 92.73;
        final double NRP_PER_USD = 1.6* INR_PER_USD;

		Scanner scanner = new Scanner(System.in);

		System.out.println("Currency Converter");
		System.out.println("1. USD to NRP");
		System.out.println("2. NRP to USD");
		System.out.println("3. USD to INR");
		System.out.println("4. INR to USD");
		System.out.println("5. NRP to INR");
		System.out.println("6. INR to NRP");
		System.out.print("Choose a conversion (1-6): ");
		int choice = scanner.nextInt();

		System.out.print("Enter amount you Want to converte: ");
		double amount = scanner.nextDouble();
		double result;
		String currency;

		switch (choice) {
			case 1:
				result = amount * NRP_PER_USD;
				currency = "NRP";
				break;
			case 2:
				result = amount / NRP_PER_USD;
				currency = "USD";
				break;
			case 3:
				result = amount * INR_PER_USD;
				currency = "INR";
				break;
			case 4:
				result = amount / INR_PER_USD;
				currency = "USD";
				break;
			case 5:
				result = amount * INR_PER_USD / NRP_PER_USD;
				currency = "INR";
				break;
			case 6:
				result = amount * NRP_PER_USD / INR_PER_USD;
				currency = "NRP";
				break;
			default:
				System.out.println("Invalid choice.");
				scanner.close();
				return;
		}

		System.out.printf("Converted amount: %.2f %s%n", result, currency);
		scanner.close();
	}
}
