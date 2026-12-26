import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        assertEquals("blue is sky the",
                new Solution().reverseWords("the sky is blue"));
    }

    @Test
    void ejemplo2() {
        assertEquals("world hello",
                new Solution().reverseWords("  hello world  "));
    }

    @Test
    void ejemplo3() {
        assertEquals("example good a",
                new Solution().reverseWords("a good   example"));
    }
}
