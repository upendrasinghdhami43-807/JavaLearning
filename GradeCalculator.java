import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of subjects: ");
        int subjectCount = scanner.nextInt();

        if (subjectCount <= 0) {
            System.out.println("The number of subjects must be greater than zero.");
            scanner.close();
            return;
        }

        double total = 0;

        for (int i = 1; i <= subjectCount; i++) {
            System.out.print("Enter marks for subject " + i + " (out of 100): ");
            double marks = scanner.nextDouble();

            if (marks < 0 || marks > 100) {
                System.out.println("Marks must be between 0 and 100.");
                i--;
                continue;
            }

            total += marks;
        }

        double average = total / subjectCount;
        String grade;

        if (average >= 90) {
            grade = "A";
        } else if (average >= 80) {
            grade = "A-";
        } else if (average >= 70) {
            grade = "B";
        } else if (average >= 60) {
            grade = "C";
        } else if (average >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        System.out.printf("Total Marks: %.2f%n", total);
        System.out.printf("Average: %.2f%%%n", average);
        System.out.println("Grade: " + grade);

        scanner.close();
    }
}