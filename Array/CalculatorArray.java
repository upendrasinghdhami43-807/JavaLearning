import java.util.Scanner;

public class CalculatorArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 5 numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();

        System.out.println("Average is " + avg(a, b, c, d, e));
        System.out.println("Maximum is " + getMax(a, b, c, d, e));
        System.out.println("Minimum is " + getMin(a, b, c, d, e));

        sc.close();
    }

    public static float avg(int a, int b, int c, int d, int e) {
        return (a + b + c + d + e) / 5.0f;
    }

    public static int getMax(int a, int b, int c, int d, int e) {
        return Math.max(Math.max(Math.max(a, b), Math.max(c, d)), e);
    }

    public static int getMin(int a, int b, int c, int d, int e) {
        return Math.min(Math.min(Math.min(a, b), Math.min(c, d)), e);
    }
}