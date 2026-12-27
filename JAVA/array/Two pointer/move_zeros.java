

import java.util.Arrays;

public class move_zeros {

    public static void moveZeroes(int[] arr) {

        // int i = 0;
        int j = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 0) {

                if (i == j) {
                    j++;

                } else {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;

                    j++;

                }

            }
        }

    }

    public static void main(String[] args) {
        int[] nums = { 1, 0, 0, 3, 12 };
        moveZeroes(nums);
        System.out.println(Arrays.toString(nums));
    }
}
