public class Solution {
    public static int maximumGap(int[] nums) {
        int n = nums.length;
        if (n < 2) return 0;
        int max = 0;
        for (int x : nums) max = Math.max(max, x);

        // radix sort: ordena por unidades, decenas, centenas...
        int[] aux = new int[n];
        for (long exp = 1; max / exp > 0; exp *= 10) {
            int[] cuenta = new int[10];
            for (int x : nums) cuenta[(int) (x / exp % 10)]++;
            for (int d = 1; d < 10; d++) cuenta[d] += cuenta[d - 1];
            // de atrás hacia adelante para que sea estable
            for (int i = n - 1; i >= 0; i--) {
                int d = (int) (nums[i] / exp % 10);
                aux[--cuenta[d]] = nums[i];
            }
            int[] tmp = nums; nums = aux; aux = tmp;
        }

        int mejor = 0;
        for (int i = 1; i < n; i++) {
            mejor = Math.max(mejor, nums[i] - nums[i - 1]);
        }
        return mejor;
    }

    public static void main(String[] args) {
        System.out.println(maximumGap(new int[]{3, 6, 9, 1}));
        System.out.println(maximumGap(new int[]{10}));
    }
}
