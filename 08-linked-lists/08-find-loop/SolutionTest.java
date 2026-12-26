import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    Solution s = new Solution();

    @Test
    void ejemplo1() {
        String esperado = "El ciclo empieza en el índice 1";
        ListNode head = Solution.build(1, 3, 2, 0, -4);
        ListNode res = s.detectCycle(head);
        assertEquals(esperado, Solution.describe(head, res));
    }

    @Test
    void ejemplo2() {
        String esperado = "El ciclo empieza en el índice 0";
        ListNode head = Solution.build(0, 1, 2);
        ListNode res = s.detectCycle(head);
        assertEquals(esperado, Solution.describe(head, res));
    }

    @Test
    void ejemplo3() {
        String esperado = "Sin ciclo";
        ListNode head = Solution.build(-1, 1);
        ListNode res = s.detectCycle(head);
        assertEquals(esperado, Solution.describe(head, res));
    }
}
