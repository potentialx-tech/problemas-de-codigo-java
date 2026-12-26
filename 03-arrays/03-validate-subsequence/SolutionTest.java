import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        assertTrue(new Solution().isSubsequence("abc", "ahbgdc"));
    }

    @Test
    void ejemplo2() {
        assertFalse(new Solution().isSubsequence("axc", "ahbgdc"));
    }
}
