import java.util.Arrays;

public class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int left = 0, right = n - 1;
        // llenamos de atrás hacia adelante
        for (int pos = n - 1; pos >= 0; pos--) {
            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];
            if (leftSquare > rightSquare) {
                result[pos] = leftSquare;
                left++;
            } else {
                result[pos] = rightSquare;
                right--;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] r1 = s.sortedSquares(new int[]{-4, -1, 0, 3, 10});
        int[] r2 = s.sortedSquares(new int[]{-7, -3, 2, 3, 11});
        System.out.println(Arrays.toString(r1));
        System.out.println(Arrays.toString(r2));
    }
}
