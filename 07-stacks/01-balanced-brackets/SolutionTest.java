import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        assertTrue(Solution.isValid("()"));
    }

    @Test
    void ejemplo2() {
        assertTrue(Solution.isValid("()[]{}"));
    }

    @Test
    void ejemplo3() {
        assertFalse(Solution.isValid("(]"));
    }
}
