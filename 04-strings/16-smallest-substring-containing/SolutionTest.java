import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        assertEquals("BANC",
                new Solution().minWindow("ADOBECODEBANC", "ABC"));
    }

    @Test
    void ejemplo2() {
        assertEquals("a", new Solution().minWindow("a", "a"));
    }

    @Test
    void ejemplo3() {
        assertEquals("", new Solution().minWindow("a", "aa"));
    }
}
