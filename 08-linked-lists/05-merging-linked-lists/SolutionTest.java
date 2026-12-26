import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        ListNode cola = Solution.lista(null, 8, 4, 5);
        ListNode a = Solution.lista(cola, 4, 1);
        ListNode b = Solution.lista(cola, 5, 6, 1);
        assertSame(cola, Solution.getIntersectionNode(a, b));
    }

    @Test
    void ejemplo2() {
        ListNode cola = Solution.lista(null, 2, 4);
        ListNode a = Solution.lista(cola, 1, 9, 1);
        ListNode b = Solution.lista(cola, 3);
        assertSame(cola, Solution.getIntersectionNode(a, b));
    }

    @Test
    void ejemplo3() {
        ListNode a = Solution.lista(null, 2, 6, 4);
        ListNode b = Solution.lista(null, 1, 5);
        assertNull(Solution.getIntersectionNode(a, b));
    }
}
