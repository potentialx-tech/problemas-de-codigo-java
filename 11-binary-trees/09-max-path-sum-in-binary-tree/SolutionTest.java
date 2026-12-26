import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        assertEquals(6, Solution.maxPathSum(Solution.arma(1, 2, 3)));
    }

    @Test
    void ejemplo2() {
        TreeNode root = Solution.arma(-10, 9, 20, null, null, 15, 7);
        assertEquals(42, Solution.maxPathSum(root));
    }
}
