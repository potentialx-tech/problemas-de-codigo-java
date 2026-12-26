import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    Solution s = new Solution();

    @Test
    void ejemplo1() {
        String[] words = {"a", "b", "ba", "bca", "bda", "bdca"};
        assertEquals(4, s.longestStrChain(words));
    }

    @Test
    void ejemplo2() {
        String[] words = {"xbc", "pcxbcf", "xb", "cxbc", "pcxbc"};
        assertEquals(5, s.longestStrChain(words));
    }

    @Test
    void ejemplo3() {
        String[] words = {"abcd", "dbqca"};
        assertEquals(1, s.longestStrChain(words));
    }
}
