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
        var res = Solution.deleteDuplicates(Solution.lista(1, 1, 2));
        assertEquals(List.of(1, 2), valores(res));
    }

    @Test
    void ejemplo2() {
        var res = Solution.deleteDuplicates(Solution.lista(1, 1, 2, 3, 3));
        assertEquals(List.of(1, 2, 3), valores(res));
    }
}
