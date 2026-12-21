import java.util.Arrays;

public class RightRotation {
    public static void main(StringDemo[] args) {

        int[] arr = { 10, 20, 30, 40, 50 };
        int k = 2;

        System.out.println("Original Array: " + Arrays.toString(arr));

        rotateRight(arr, k);

        System.out.println("Right Rotated (" + k + "): " + Arrays.toString(arr));
    }

    public static void rotateRight(int[] nums, int k) {
        int n = nums.length;
        if (n == 0)
            return;

        k = k % n;

        reverse(nums, 0, n - 1);

        reverse(nums, 0, k - 1);

        reverse(nums, k, n - 1);
    }

    private static void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}
