import java.util.Scanner;

public class CafeSystem {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		double totalBill=0;
        char again;
        do{
            System.out.println("          SIMPLE CAFE    MENU       ");
            System.out.print("Cafe Menu");
            System.out.println("         cafe item  1 ( 10$)    ");
            System.out.println("        cafe item  2  (20$)");
            System.out.println("       cafe item    3  (30$)  ");
            System.out.println("         cafe item   4   (40$)    ");
            System.out.println("         cafe item   5    (50$)   ");
            System.out.print("Enter A Choice");
            int choice = Sc.nextInt();
            System
        }


		
		
	






















		boolean ordering = true;
		while (ordering) {
			printMenu();
			System.out.print("Choose an item number (0 to finish): ");

			if (!scanner.hasNextInt()) {
				System.out.println("Please enter a valid number.\n");
				scanner.next();
				continue;
			}

			int choice = scanner.nextInt();
			if (choice == 0) {
				ordering = false;
			} else if (choice < 1 || choice > ITEMS.length) {
				System.out.println("That item is not on the menu.\n");
			} else {
				System.out.print("Quantity: ");
				if (!scanner.hasNextInt()) {
					System.out.println("Please enter a valid quantity.\n");
					scanner.next();
					continue;
				}

				int quantity = scanner.nextInt();
				if (quantity <= 0) {
					System.out.println("Quantity must be greater than zero.\n");
				} else {
					quantities[choice - 1] += quantity;
					System.out.println(quantity + " x " + ITEMS[choice - 1] + " added.\n");
				}
			}
		}

		printReceipt(quantities);
		scanner.close();
	}

	private static void printMenu() {
		System.out.println("Menu:");
		for (int i = 0; i < ITEMS.length; i++) {
			System.out.printf("%d. %-12s $%.2f%n", i + 1, ITEMS[i], PRICES[i]);
		}
		System.out.println("0. Finish order");
	}

	private static void printReceipt(int[] quantities) {
		double subtotal = 0.0;

		System.out.println("\n================================");
		System.out.println("              RECEIPT           ");
		System.out.println("================================");
		System.out.printf("%-14s %3s %8s%n", "Item", "Qty", "Amount");
		System.out.println("--------------------------------");

		for (int i = 0; i < ITEMS.length; i++) {
			if (quantities[i] > 0) {
				double lineTotal = quantities[i] * PRICES[i];
				subtotal += lineTotal;
				System.out.printf("%-14s %3d $%7.2f%n", ITEMS[i], quantities[i], lineTotal);
			}
		}

		double tax = subtotal * TAX_RATE;
		double total = subtotal + tax;
		System.out.println("--------------------------------");
		System.out.printf("Subtotal:             $%7.2f%n", subtotal);
		System.out.printf("Tax (%.0f%%):             $%7.2f%n", TAX_RATE * 100, tax);
		System.out.printf("Total:                 $%7.2f%n", total);
		System.out.println("================================");
		System.out.println("Thank you for visiting!");
	}
}
