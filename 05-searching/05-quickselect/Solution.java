import java.util.Random;

public class Solution {
    private final Random random = new Random();

    public int findKthLargest(int[] nums, int k) {
        int target = nums.length - k;
        int left = 0, right = nums.length - 1;
        while (true) {
            int pivot = nums[left + random.nextInt(right - left + 1)];
            int lt = left, i = left, gt = right;
            while (i <= gt) {
                if (nums[i] < pivot) {
                    swap(nums, lt++, i++);
                } else if (nums[i] > pivot) {
                    swap(nums, i, gt--);
                } else {
                    i++;
                }
            }
            if (target < lt) {
                right = lt - 1;
            } else if (target > gt) {
                left = gt + 1;
            } else {
                return pivot;
            }
        }
    }

    private void swap(int[] nums, int a, int b) {
        int tmp = nums[a];
        nums[a] = nums[b];
        nums[b] = tmp;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] a = {3, 2, 1, 5, 6, 4};
        System.out.println(s.findKthLargest(a, 2));
        int[] b = {3, 2, 3, 1, 2, 4, 5, 5, 6};
        System.out.println(s.findKthLargest(b, 4));
    }
}
