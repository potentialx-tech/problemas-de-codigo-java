import java.util.HashSet;
import java.util.Set;

public class Solution {
    public int maximumNumberOfStringPairs(String[] words) {
        Set<String> seen = new HashSet<>();
        int pairs = 0;
        for (String word : words) {
            String reversed = new StringBuilder(word).reverse().toString();
            if (seen.contains(reversed)) {
                pairs++;
            }
            seen.add(word);
        }
        return pairs;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.maximumNumberOfStringPairs(
            new String[] {"cd", "ac", "dc", "ca", "zz"}));
        System.out.println(s.maximumNumberOfStringPairs(
            new String[] {"ab", "ba", "cc"}));
        System.out.println(s.maximumNumberOfStringPairs(
            new String[] {"aa", "ab"}));
    }
}
