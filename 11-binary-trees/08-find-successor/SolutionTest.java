import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        TreeNode a = Solution.arma(2, 1, 3);
        TreeNode res = Solution.inorderSuccessor(Solution.busca(a, 1));
        assertEquals(2, res.val);
    }

    @Test
    void ejemplo2() {
        TreeNode b = Solution.arma(5, 3, 6, 2, 4, null, null, 1);
        assertNull(Solution.inorderSuccessor(Solution.busca(b, 6)));
    }

    @Test
    void ejemplo3() {
        TreeNode b = Solution.arma(5, 3, 6, 2, 4, null, null, 1);
        TreeNode res = Solution.inorderSuccessor(Solution.busca(b, 4));
        assertEquals(5, res.val);
    }
}
