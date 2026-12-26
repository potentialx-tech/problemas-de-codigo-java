import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        TreeNode root = Solution.arma(3, 9, 20, null, null, 15, 7);
        assertTrue(Solution.isBalanced(root));
    }

    @Test
    void ejemplo2() {
        TreeNode root = Solution.arma(1, 2, 2, 3, 3, null, null, 4, 4);
        assertFalse(Solution.isBalanced(root));
    }

    @Test
    void ejemplo3() {
        assertTrue(Solution.isBalanced(Solution.arma()));
    }
}
