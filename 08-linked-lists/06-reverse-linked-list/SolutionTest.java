import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class SolutionTest {
    static Solution.ListNode lista(int... v) {
        Solution.ListNode h = null;
        for (int i = v.length - 1; i >= 0; i--) {
            Solution.ListNode n = new Solution.ListNode(v[i]);
            n.next = h;
            h = n;
        }
        return h;
    }

    static List<Integer> valores(Solution.ListNode h) {
        List<Integer> out = new ArrayList<>();
        for (; h != null; h = h.next) out.add(h.val);
        return out;
    }

    @Test
    void ejemplo1() {
        var res = Solution.reverseList(lista(1, 2, 3, 4, 5));
        assertEquals(List.of(5, 4, 3, 2, 1), valores(res));
    }

    @Test
    void ejemplo2() {
        var res = Solution.reverseList(lista(1, 2));
        assertEquals(List.of(2, 1), valores(res));
    }

    @Test
    void ejemplo3() {
        var res = Solution.reverseList(lista());
        assertEquals(List.of(), valores(res));
    }
}
