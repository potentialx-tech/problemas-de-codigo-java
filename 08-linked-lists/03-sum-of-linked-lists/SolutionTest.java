import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class SolutionTest {
    static List<Integer> valores(ListNode h) {
        List<Integer> out = new ArrayList<>();
        for (; h != null; h = h.next) out.add(h.val);
        return out;
    }

    @Test
    void ejemplo1() {
        var res = Solution.addTwoNumbers(Solution.lista(2, 4, 3),
                Solution.lista(5, 6, 4));
        assertEquals(List.of(7, 0, 8), valores(res));
    }

    @Test
    void ejemplo2() {
        var res = Solution.addTwoNumbers(Solution.lista(0),
                Solution.lista(0));
        assertEquals(List.of(0), valores(res));
    }

    @Test
    void ejemplo3() {
        var res = Solution.addTwoNumbers(
                Solution.lista(9, 9, 9, 9, 9, 9, 9),
                Solution.lista(9, 9, 9, 9));
        assertEquals(List.of(8, 9, 9, 9, 0, 0, 0, 1), valores(res));
    }
}
