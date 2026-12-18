import java.util.Scanner;

public class EachDataTy[e] {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Enter String Data Type ");
		String name = scanner.nextLine();

		System.out.print("Enter your age: ");
		int age = scanner.nextInt();
		scanner.nextLine();

		System.out.print("Enter your email: ");
		String email = scanner.nextLine();

        System.out.print("Enter your Subject: ");
		String subject = scanner.nextLine();

		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Email: " + email);
		System.out.println("Subject: " + subject);

		scanner.close();
	}
}
