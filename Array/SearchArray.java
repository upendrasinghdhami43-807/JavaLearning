import java.util.Scanner;

public class SearchArray {
    public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Enter , How array you want: ");
		int size = scanner.nextInt();
		int[] numbers = new int[size];

		System.out.println("Enter " + size + " integers:");
		for (int i = 0; i < size; i++) {
			numbers[i] = scanner.nextInt();
		}

		System.out.print("Enter the number to search for: ");
		int target = scanner.nextInt();

		boolean found = false;
		for (int number : numbers) {
			if (number == target) {
				found = true;
				break;
			}
		}

		if (found) {
			System.out.println(target + " was found in the array.");
		} else {
			System.out.println(target + " was not found in the array.");
		}

		scanner.close();
	}
}
