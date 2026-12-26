import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        TreeNode raiz = TreeNode.arma(1, 4, 3, 2, 4, 2, 5,
                null, null, null, null, null, null, 4, 6);
        assertEquals(20, Solution.maxSumBST(raiz));
    }

    @Test
    void ejemplo2() {
        TreeNode raiz = TreeNode.arma(4, 3, null, 1, 2);
        assertEquals(2, Solution.maxSumBST(raiz));
    }

    @Test
    void ejemplo3() {
        assertEquals(0, Solution.maxSumBST(TreeNode.arma(-4, -2, -5)));
    }
}
