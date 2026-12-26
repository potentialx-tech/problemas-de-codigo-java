import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        TreeNode raiz = Solution.arma(1, 2, 3, 4, 5);
        assertEquals(3, Solution.diameterOfBinaryTree(raiz));
    }

    @Test
    void ejemplo2() {
        TreeNode raiz = Solution.arma(1, 2);
        assertEquals(1, Solution.diameterOfBinaryTree(raiz));
    }
}
