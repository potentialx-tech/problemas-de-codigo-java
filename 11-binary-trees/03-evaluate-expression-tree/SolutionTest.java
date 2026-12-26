import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        TreeNode raiz = Solution.arma(2, 1, 3, null, null, 0, 1);
        assertTrue(Solution.evaluateTree(raiz));
    }

    @Test
    void ejemplo2() {
        assertFalse(Solution.evaluateTree(Solution.arma(0)));
    }
}
