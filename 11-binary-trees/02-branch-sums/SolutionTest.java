import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        TreeNode raiz = Solution.arma(1, 2, 3, null, 5);
        assertEquals(List.of("1->2->5", "1->3"),
                Solution.binaryTreePaths(raiz));
    }

    @Test
    void ejemplo2() {
        TreeNode raiz = Solution.arma(1);
        assertEquals(List.of("1"), Solution.binaryTreePaths(raiz));
    }
}
