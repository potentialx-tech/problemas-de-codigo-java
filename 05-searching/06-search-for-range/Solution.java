import java.util.Arrays;

public class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = lowerBound(nums, target);
        if (first == nums.length || nums[first] != target) {
            return new int[]{-1, -1};
        }
        int last = lowerBound(nums, target + 1) - 1;
        return new int[]{first, last};
    }

    private int lowerBound(int[] nums, int value) {
        int left = 0, right = nums.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < value) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums = {5, 7, 7, 8, 8, 10};
        System.out.println(Arrays.toString(s.searchRange(nums, 8)));
        System.out.println(Arrays.toString(s.searchRange(nums, 6)));
        int[] vacio = {};
        System.out.println(Arrays.toString(s.searchRange(vacio, 0)));
    }
}
