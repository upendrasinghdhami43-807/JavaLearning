import java.util.Random;
import java.util.Scanner;

public class RandomArray {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Random random = new Random();

		System.out.print("Enter the array size: ");
		int size = scanner.nextInt();

		if (size < 0) {
			System.out.println("Array is not nageative .");
			scanner.close();
			return;
		}

		int[] numbers = new int[size];
		for (int i = 0; i < numbers.length; i++) {
			numbers[i] = random.nextInt(100); // Values from 0 to 99
		}

		System.out.print("Random array: ");
		for (int number : numbers) {
			System.out.print(number + " ");
		}
		System.out.println();

		scanner.close();
	}
}
