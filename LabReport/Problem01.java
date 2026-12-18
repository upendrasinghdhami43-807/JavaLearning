



import java.util.Scanner;

// WAP to read and display values of different data types

public class Problem01 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter all types of Primitive java types:\n1. byte\n2. short\n3. int\n4. long\n5. float\n6. double\n7. char\n8. boolean\n");

        byte b = sc.nextByte();
        short s = sc.nextShort();
        int i = sc.nextInt();
        long l = sc.nextLong();
        float f = sc.nextFloat();
        double d = sc.nextDouble();
        char c = sc.next().charAt(0);
        boolean bool = sc.nextBoolean();

        System.out.println("Entered Values \nbyte: " + b + "\nshort: " + s + "\nint: " + i + "\nlong: " + l + "\nfloat: " + f + "\ndouble: " + d + "\nchar: " + c + "\nboolean: " + bool + "\n");

        sc.close();
    }
}