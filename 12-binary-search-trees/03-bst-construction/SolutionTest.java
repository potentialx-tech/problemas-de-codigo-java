import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        TreeNode raiz = TreeNode.arma(5, 3, 6, 2, 4, null, 7);
        raiz = Solution.deleteNode(raiz, 3);
        assertEquals("[5,4,6,2,null,null,7]", TreeNode.texto(raiz));
    }

    @Test
    void ejemplo2() {
        TreeNode raiz = TreeNode.arma(5, 3, 6, 2, 4, null, 7);
        raiz = Solution.deleteNode(raiz, 0);
        assertEquals("[5,3,6,2,4,null,7]", TreeNode.texto(raiz));
    }

    @Test
    void ejemplo3() {
        TreeNode raiz = Solution.deleteNode(TreeNode.arma(), 0);
        assertEquals("[]", TreeNode.texto(raiz));
    }
}
