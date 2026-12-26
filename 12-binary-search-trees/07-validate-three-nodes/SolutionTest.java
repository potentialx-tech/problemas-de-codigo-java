import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        TreeNode r = TreeNode.arma(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
        TreeNode p = TreeNode.busca(r, 2), q = TreeNode.busca(r, 8);
        assertEquals(6, Solution.lowestCommonAncestor(r, p, q).val);
    }

    @Test
    void ejemplo2() {
        TreeNode r = TreeNode.arma(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
        TreeNode p = TreeNode.busca(r, 2), q = TreeNode.busca(r, 4);
        assertEquals(2, Solution.lowestCommonAncestor(r, p, q).val);
    }

    @Test
    void ejemplo3() {
        TreeNode r = TreeNode.arma(2, 1);
        assertEquals(2, Solution.lowestCommonAncestor(r, r, r.left).val);
    }
}
