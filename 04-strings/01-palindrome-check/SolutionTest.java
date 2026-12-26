import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        String s = "A man, a plan, a canal: Panama";
        assertTrue(Solution.isPalindrome(s));
    }

    @Test
    void ejemplo2() {
        assertFalse(Solution.isPalindrome("race a car"));
    }

    @Test
    void ejemplo3() {
        assertTrue(Solution.isPalindrome(" "));
    }
}
