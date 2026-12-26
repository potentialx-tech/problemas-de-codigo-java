import java.util.Arrays;

public class Solution {
    public static int[] sortArray(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n - 1; i++) {
            // busca el mínimo de la parte sin ordenar
            int minimo = i;
            for (int j = i + 1; j < n; j++) {
                if (nums[j] < nums[minimo]) {
                    minimo = j;
                }
            }
            int tmp = nums[i];
            nums[i] = nums[minimo];
            nums[minimo] = tmp;
        }
        return nums;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(sortArray(new int[]{5, 2, 3, 1})));
        System.out.println(Arrays.toString(sortArray(new int[]{5, 1, 1, 2, 0, 0})));
    }
}
