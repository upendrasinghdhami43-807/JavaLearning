import java.util.Scanner;

public class Problem02 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Enter the number of subjects: ");
		int subjectCount = scanner.nextInt();

		if (subjectCount <= 0) {
			System.out.println("Number of subjects must be greater than zero.");
			scanner.close();
			return;
		}

		int totalMarks = 0;
		boolean validMarks = true;

		for (int i = 1; i <= subjectCount; i++) {
			System.out.print("Enter marks for subject " + i + " (0-100): ");
			int marks = scanner.nextInt();

			if (marks < 0 || marks > 100) {
				validMarks = false;
			}
			totalMarks += marks;
		}

		if (!validMarks) {
			System.out.println("Marks must be between 0 and 100.");
		} else {
			double percentage = (double) totalMarks / subjectCount;
			String grade;

			if (percentage >= 90) {
				grade = "A+";
			} else if (percentage >= 80) {
				grade = "A";
			} else if (percentage >= 70) {
				grade = "B";
			} else if (percentage >= 60) {
				grade = "C";
			} else if (percentage >= 50) {
				grade = "D";
			} else {
				grade = "F";
			}

			System.out.println("Total marks: " + totalMarks);
			System.out.printf("Percentage: %.2f%%%n", percentage);
			System.out.println("Grade: " + grade);
		}

		scanner.close();
	}
}
