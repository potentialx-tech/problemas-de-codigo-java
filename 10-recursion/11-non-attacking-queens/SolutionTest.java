import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    Solution s = new Solution();

    @Test
    void ejemplo1() {
        assertEquals(2, s.nonAttackingQueens(4));
    }

    @Test
    void ejemplo2() {
        assertEquals(1, s.nonAttackingQueens(1));
    }

    @Test
    void ejemplo3() {
        assertEquals(92, s.nonAttackingQueens(8));
    }
}
