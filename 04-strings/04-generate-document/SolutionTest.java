import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        assertFalse(new Solution().canConstruct("a", "b"));
    }

    @Test
    void ejemplo2() {
        assertFalse(new Solution().canConstruct("aa", "ab"));
    }

    @Test
    void ejemplo3() {
        assertTrue(new Solution().canConstruct("aa", "aab"));
    }
}
