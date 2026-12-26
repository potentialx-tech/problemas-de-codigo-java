import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {
    Solution s = new Solution();

    @Test
    void ejemplo1() {
        assertTrue(s.isPalindrome(Solution.build(1, 2, 2, 1)));
    }

    @Test
    void ejemplo2() {
        assertFalse(s.isPalindrome(Solution.build(1, 2)));
    }

    @Test
    void ejemplo3() {
        assertTrue(s.isPalindrome(Solution.build(1, 2, 3, 2, 1)));
    }
}
