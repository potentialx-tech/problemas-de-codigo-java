import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        String s = "abcabcbb";
        assertEquals(3, Solution.lengthOfLongestSubstring(s));
    }

    @Test
    void ejemplo2() {
        String s = "bbbbb";
        assertEquals(1, Solution.lengthOfLongestSubstring(s));
    }

    @Test
    void ejemplo3() {
        String s = "pwwkew";
        assertEquals(3, Solution.lengthOfLongestSubstring(s));
    }
}
