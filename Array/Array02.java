// WAP to area 5 subject marks , find sum and find avg , and display grades


import java.util.Scanner;
import java.util.Arrays;
public class Array02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] marks = new int[5];

        System.out.println("Enter marks for 5 subjects:");
        for (int i = 0; i < 5; i++) {
            marks[i] = scanner.nextInt();
        }

        // Find sum and average
        double sum = 0;
        for (int i = 0; i < 5; i++) {
            sum += marks[i];
        }
        double average = sum / 5;

        // Display grades
        System.out.println("Sum of marks: " + sum);
        System.out.println("Average of marks: " + average);

        if (average >= 90) {
            System.out.println("Grade: A");
        } else if (average >= 80) {
            System.out.println("Grade: A-");
        } else if (average >= 70) {
            System.out.println("Grade: B+");
        } else if (average >= 60) {
            System.out.println("Grade: B");
        } else {
            System.out.println("Grade: F");
        }

        scanner.close();
    }
}