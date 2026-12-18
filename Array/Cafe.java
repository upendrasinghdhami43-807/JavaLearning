import java.util.Scanner;

    public class Cafe{

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            double totalBill = 0;
            char again;

            do {
                System.out.println("\n      SIMPLE CAFE MENU      ");
                System.out.println("----------------------------");
                System.out.println("1. Cafe Item 1  ($10)");
                System.out.println("2. Cafe Item 2  ($20)");
                System.out.println("3. Cafe Item 3  ($30)");
                System.out.println("4. Cafe Item 4  ($40)");
                System.out.println("5. Cafe Item 5  ($50)");
                System.out.println("----------------------------");

                System.out.print("Enter your choice (1-5): ");
                int choice = scanner.nextInt();

                if (choice >= 1 && choice <= 5) {
                    System.out.print("Enter quantity: ");
                    int quantity = scanner.nextInt();

                    double price = 0;
                    switch (choice) {
                        case 1:
                            price = 10;
                            break;
                        case 2:
                            price = 20;
                            break;
                        case 3:
                            price = 30;
                            break;
                        case 4:
                            price = 40;
                            break;
                        case 5:
                            price = 50;
                            break;
                    }

                    double itemTotal = price * quantity;
                    totalBill += itemTotal;
                    System.out.println("Added to bill: $" + itemTotal);
                } else {
                    System.out.println("Invalid choice! Please select 1 to 5.");
                }

                System.out.print("Do you want to order again? (y/n): ");
                again = scanner.next().charAt(0);

            } while (again == 'y' || again == 'Y');

            System.out.println("\n============================");
            System.out.println("Total Bill: $" + totalBill);
            System.out.println("Thank you for visiting");
            System.out.println("============================");

            scanner.close();
        }
    }
