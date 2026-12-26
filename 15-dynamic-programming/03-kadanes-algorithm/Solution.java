public class Solution {
    public static int maxSubArray(int[] nums) {
        // mejor suma que termina aquí y mejor global
        int actual = nums[0];
        int mejor = nums[0];
        for (int i = 1; i < nums.length; i++) {
            // ¿sigo con lo que traigo o empiezo de nuevo?
            actual = Math.max(nums[i], actual + nums[i]);
            mejor = Math.max(mejor, actual);
        }
        return mejor;
    }

    public static void main(String[] args) {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(maxSubArray(nums));
    }
}
