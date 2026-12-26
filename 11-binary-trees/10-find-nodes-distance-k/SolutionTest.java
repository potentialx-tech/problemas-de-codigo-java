import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        TreeNode a = TreeNode.arma(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
        TreeNode t = TreeNode.busca(a, 5);
        List<Integer> r = new Solution().distanceK(a, t, 2);
        Collections.sort(r);   // el orden no importa
        assertEquals(List.of(1, 4, 7), r);
    }

    @Test
    void ejemplo2() {
        TreeNode b = TreeNode.arma(1);
        TreeNode t = TreeNode.busca(b, 1);
        List<Integer> r = new Solution().distanceK(b, t, 3);
        assertTrue(r.isEmpty());
    }
}
