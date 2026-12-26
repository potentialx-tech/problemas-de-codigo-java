import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {
    public List<String> commonChars(String[] words) {
        int[] minCount = new int[26];
        Arrays.fill(minCount, Integer.MAX_VALUE);
        for (String word : words) {
            int[] count = new int[26];
            for (int i = 0; i < word.length(); i++) {
                count[word.charAt(i) - 'a']++;
            }
            for (int c = 0; c < 26; c++) {
                minCount[c] = Math.min(minCount[c], count[c]);
            }
        }
        List<String> result = new ArrayList<>();
        for (int c = 0; c < 26; c++) {
            for (int k = 0; k < minCount[c]; k++) {
                result.add(String.valueOf((char) ('a' + c)));
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        String[] a = {"bella", "label", "roller"};
        String[] b = {"cool", "lock", "cook"};
        System.out.println(s.commonChars(a));
        System.out.println(s.commonChars(b));
    }
}
