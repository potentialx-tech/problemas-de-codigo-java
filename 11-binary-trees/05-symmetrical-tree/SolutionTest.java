import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        TreeNode raiz = Solution.arma(1, 2, 2, 3, 4, 4, 3);
        assertTrue(Solution.isSymmetric(raiz));
    }

    @Test
    void ejemplo2() {
        TreeNode raiz = Solution.arma(1, 2, 2, null, 3, null, 3);
        assertFalse(Solution.isSymmetric(raiz));
    }
}
