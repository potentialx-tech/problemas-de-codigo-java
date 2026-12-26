import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        TreeNode raiz = TreeNode.arma(1, 3, null, null, 2);
        Solution.recoverTree(raiz);
        assertEquals("[3,1,null,null,2]", TreeNode.texto(raiz));
    }

    @Test
    void ejemplo2() {
        TreeNode raiz = TreeNode.arma(3, 1, 4, null, null, 2);
        Solution.recoverTree(raiz);
        assertEquals("[2,1,4,null,null,3]", TreeNode.texto(raiz));
    }
}
