public class Solution {
    public String minWindow(String s, String t) {
        int[] need = new int[128];
        for (int i = 0; i < t.length(); i++) {
            need[t.charAt(i)]++;
        }
        int missing = t.length();
        int left = 0;
        int bestStart = 0;
        int bestLength = Integer.MAX_VALUE;
        for (int right = 0; right < s.length(); right++) {
            if (need[s.charAt(right)]-- > 0) {
                missing--;
            }
            while (missing == 0) {
                if (right - left + 1 < bestLength) {
                    bestLength = right - left + 1;
                    bestStart = left;
                }
                if (++need[s.charAt(left)] > 0) {
                    missing++;
                }
                left++;
            }
        }
        if (bestLength == Integer.MAX_VALUE) {
            return "";
        }
        return s.substring(bestStart, bestStart + bestLength);
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        String q = "\"";
        System.out.println(q + s.minWindow("ADOBECODEBANC", "ABC") + q);
        System.out.println(q + s.minWindow("a", "a") + q);
        System.out.println(q + s.minWindow("a", "aa") + q);
    }
}
