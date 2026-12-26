import java.util.ArrayList;
import java.util.List;

public class Solution {
    private int[] countLetters(String word) {
        int[] count = new int[26];
        for (int i = 0; i < word.length(); i++) {
            count[word.charAt(i) - 'a']++;
        }
        return count;
    }

    public List<String> wordSubsets(String[] words1, String[] words2) {
        int[] required = new int[26];
        for (String word : words2) {
            int[] count = countLetters(word);
            for (int c = 0; c < 26; c++) {
                required[c] = Math.max(required[c], count[c]);
            }
        }
        List<String> result = new ArrayList<>();
        for (String word : words1) {
            int[] count = countLetters(word);
            boolean universal = true;
            for (int c = 0; c < 26; c++) {
                if (count[c] < required[c]) {
                    universal = false;
                    break;
                }
            }
            if (universal) {
                result.add(word);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        String[] w1 = {"lemon", "apple", "orange", "grape", "mango"};
        System.out.println(s.wordSubsets(w1, new String[]{"e", "o"}));
        System.out.println(s.wordSubsets(w1, new String[]{"p", "e"}));
        System.out.println(s.wordSubsets(w1, new String[]{"pp", "ae"}));
    }
}
