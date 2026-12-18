import java.util.Arrays;

    public class Array01 {
        public static void main(String[] args) {
            int[] scores = {45, 46, 67, 678};

            // Display array elements
            System.out.println("Array elements are: " + Arrays.toString(scores));

            //length of array
            System.out.println("Length of array is: " + scores.length);

        //first elememnt
            System.out.println("First element of array is: " + scores[0]);

        //last element
        System.out.println("Last element of array is: " + scores[scores.length - 1]);

        //sum and average
        double sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }
        double average = (double) sum / scores.length;
        System.out.println("Sum of array elements is: " + sum);
        System.out.println("Average of array elements is: " + average);
        }
    }