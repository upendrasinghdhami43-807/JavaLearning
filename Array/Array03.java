// WAP to find max and min in array of int[] nums = {12, 17, 7, -2, -13, 99}

public class Array03 {
    public static void main(String[] args) {
        int[] nums = {12, 17, 7, -2, -13, 99};

        int max = nums[0];
        int min = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
            if (nums[i] < min) {
                min = nums[i];
            }
        }

        System.out.println("Max value in array: " + max);
        System.out.println("Min value in array: " + min);
    }
}
