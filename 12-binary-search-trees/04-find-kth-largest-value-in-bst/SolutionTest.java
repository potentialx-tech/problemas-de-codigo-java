import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        TreeNode raiz = TreeNode.arma(3, 1, 4, null, 2);
        assertEquals(1, Solution.kthSmallest(raiz, 1));
    }

    @Test
    void ejemplo2() {
        TreeNode raiz = TreeNode.arma(5, 3, 6, 2, 4, null, null, 1);
        assertEquals(3, Solution.kthSmallest(raiz, 3));
    }
}
