import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        TreeNode raiz = TreeNode.arma(1, null, 2, 3);
        assertEquals(List.of(1, 3, 2), Solution.inorderTraversal(raiz));
    }

    @Test
    void ejemplo2() {
        TreeNode raiz = TreeNode.arma();
        assertEquals(List.of(), Solution.inorderTraversal(raiz));
    }

    @Test
    void ejemplo3() {
        TreeNode raiz = TreeNode.arma(4, 2, 6, 1, 3, 5, 7);
        List<Integer> esperado = List.of(1, 2, 3, 4, 5, 6, 7);
        assertEquals(esperado, Solution.inorderTraversal(raiz));
    }
}
