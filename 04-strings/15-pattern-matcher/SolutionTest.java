import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        assertTrue(new Solution()
                .wordPatternMatch("abab", "redblueredblue"));
    }

    @Test
    void ejemplo2() {
        assertTrue(new Solution()
                .wordPatternMatch("aaaa", "asdasdasdasd"));
    }

    @Test
    void ejemplo3() {
        assertFalse(new Solution()
                .wordPatternMatch("aabb", "xyzabcxzyabc"));
    }
}
