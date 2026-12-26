public class Solution {
    public int fixedPoint(int[] arr) {
        int left = 0, right = arr.length - 1, answer = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] < mid) {
                left = mid + 1;
            } else {
                if (arr[mid] == mid) {
                    answer = mid;
                }
                right = mid - 1;
            }
        }
        return answer;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.fixedPoint(new int[]{-10, -5, 0, 3, 7}));
        System.out.println(s.fixedPoint(new int[]{0, 2, 5, 8, 17}));
        System.out.println(s.fixedPoint(new int[]{-10, -5, 3, 4, 7, 9}));
    }
}
