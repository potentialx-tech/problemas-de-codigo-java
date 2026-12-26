import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        TreeNode raiz = TreeNode.arma(4, 2, 5, 1, 3);
        assertEquals(4, Solution.closestValue(raiz, 3.714286));
    }

    @Test
    void ejemplo2() {
        TreeNode raiz = TreeNode.arma(1);
        assertEquals(1, Solution.closestValue(raiz, 4.428571));
    }

    @Test
    void ejemplo3() {
        TreeNode raiz = TreeNode.arma(4, 2, 5, 1, 3);
        assertEquals(3, Solution.closestValue(raiz, 3.5));
    }
}
