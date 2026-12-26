import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        assertTrue(new Solution().isOneEditDistance("ab", "acb"));
    }

    @Test
    void ejemplo2() {
        assertFalse(new Solution().isOneEditDistance("", ""));
    }

    @Test
    void ejemplo3() {
        assertTrue(new Solution().isOneEditDistance("1203", "1213"));
    }
}
