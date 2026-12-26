import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        assertEquals(2, Solution.climbStairs(2));
    }

    @Test
    void ejemplo2() {
        assertEquals(3, Solution.climbStairs(3));
    }
}
