import java.util.Arrays;

public class Solution {
    public static int[] sortArray(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            int actual = nums[i];
            int j = i - 1;
            // recorre a la derecha los mayores que actual
            while (j >= 0 && nums[j] > actual) {
                nums[j + 1] = nums[j];
                j--;
            }
            nums[j + 1] = actual;
        }
        return nums;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(sortArray(new int[]{5, 2, 3, 1})));
        System.out.println(Arrays.toString(sortArray(new int[]{5, 1, 1, 2, 0, 0})));
    }
}
