
public class maximum_subarray {

    public static int maximumSubarray(int[] nums) {

        int maximumSum = nums[0];
        int currentSum = nums[0];

        for (int i = 0; i < nums.length; i++) {
            currentSum = currentSum + nums[i];

            if (currentSum > maximumSum) {
                currentSum = maximumSum;
            }
        }

        return maximumSum > currentSum ? maximumSum : currentSum;
    }

    public static void main() {

        int[] array = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };

        System.out.println(maximumSubarray(array));
    }
}
