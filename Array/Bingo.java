//bingo
//Enter a No. of players: 4
//[] []
//start Game
//..poll a number
//write in files Bingo.java
//search array int[] nums = {-1, 10, 99, 111, 16, 19}

import java.util.Arrays;
import java.util.Scanner;
 
 public class Bingo {
    public static void main(String[] args) {
        int[] nums = {-1, 10, 99, 111, 16, 19};
        Scanner scanner = new Scanner(System.in);

        System.out.println("Array elements are: " + Arrays.toString(nums));
        System.out.print("Enter a number to search in the array: ");
        int target = scanner.nextInt();

        boolean found = false;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                found = true;
                System.out.println("Number " + target + " found at index: " + i);
                break;
            }
        }

        if (!found) {
            System.out.println("Number " + target + " not found in the array.");
        }

        scanner.close();
    }
}
