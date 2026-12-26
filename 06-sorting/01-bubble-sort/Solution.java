import java.util.Arrays;

public class Solution {
    public static int[] sortArray(int[] nums) {
        int n = nums.length;
        for (int pasada = 0; pasada < n - 1; pasada++) {
            boolean huboCambio = false;
            // al final de cada pasada, el mayor que quedaba ya está en su lugar
            for (int i = 0; i < n - 1 - pasada; i++) {
                if (nums[i] > nums[i + 1]) {
                    int tmp = nums[i];
                    nums[i] = nums[i + 1];
                    nums[i + 1] = tmp;
                    huboCambio = true;
                }
            }
            if (!huboCambio) break;  // ya estaba ordenado
        }
        return nums;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(sortArray(new int[]{5, 2, 3, 1})));
        System.out.println(Arrays.toString(sortArray(new int[]{5, 1, 1, 2, 0, 0})));
    }
}
