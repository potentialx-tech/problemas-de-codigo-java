public class Solution {
    public int thirdMax(int[] nums) {
        long first = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        long third = Long.MIN_VALUE;
        for (int x : nums) {
            if (x == first || x == second || x == third) {
                continue;
            }
            if (x > first) {
                third = second;
                second = first;
                first = x;
            } else if (x > second) {
                third = second;
                second = x;
            } else if (x > third) {
                third = x;
            }
        }
        return third == Long.MIN_VALUE ? (int) first : (int) third;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.thirdMax(new int[]{3, 2, 1}));
        System.out.println(s.thirdMax(new int[]{1, 2}));
        System.out.println(s.thirdMax(new int[]{2, 2, 3, 1}));
    }
}
