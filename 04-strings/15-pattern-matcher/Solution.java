import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Solution {
    public boolean wordPatternMatch(String pattern, String s) {
        return match(pattern, 0, s, 0, new HashMap<>(), new HashSet<>());
    }

    private boolean match(String pattern, int p, String s, int i,
                          Map<Character, String> map, Set<String> used) {
        if (p == pattern.length()) {
            return i == s.length();
        }
        char letter = pattern.charAt(p);
        String word = map.get(letter);
        if (word != null) {
            if (!s.startsWith(word, i)) {
                return false;
            }
            return match(pattern, p + 1, s, i + word.length(), map, used);
        }
        for (int end = i + 1; end <= s.length(); end++) {
            String candidate = s.substring(i, end);
            if (used.contains(candidate)) {
                continue;
            }
            map.put(letter, candidate);
            used.add(candidate);
            if (match(pattern, p + 1, s, end, map, used)) {
                return true;
            }
            map.remove(letter);
            used.remove(candidate);
        }
        return false;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.wordPatternMatch("abab", "redblueredblue"));
        System.out.println(s.wordPatternMatch("aaaa", "asdasdasdasd"));
        System.out.println(s.wordPatternMatch("aabb", "xyzabcxzyabc"));
    }
}
