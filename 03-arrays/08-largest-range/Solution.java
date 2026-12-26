import java.util.HashSet;
import java.util.Set;

public class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int x : nums) {
            set.add(x);
        }
        int best = 0;
        for (int x : set) {
            // si existe x - 1, x no es inicio
            if (set.contains(x - 1)) {
                continue;
            }
            int length = 1;
            while (set.contains(x + length)) {
                length++;
            }
            best = Math.max(best, length);
        }
        return best;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] a = {100, 4, 200, 1, 3, 2};
        int[] b = {0, 3, 7, 2, 5, 8, 4, 6, 0, 1};
        int[] c = {1, 0, 1, 2};
        System.out.println(s.longestConsecutive(a));
        System.out.println(s.longestConsecutive(b));
        System.out.println(s.longestConsecutive(c));
    }
}
