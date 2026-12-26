import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        assertEquals(2, new Solution().longestValidParentheses("(()"));
    }

    @Test
    void ejemplo2() {
        assertEquals(4, new Solution().longestValidParentheses(")()())"));
    }

    @Test
    void ejemplo3() {
        assertEquals(0, new Solution().longestValidParentheses(""));
    }
}
