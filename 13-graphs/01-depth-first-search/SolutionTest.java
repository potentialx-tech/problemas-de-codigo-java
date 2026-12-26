import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        Integer[] root = {1, null, 3, 2, 4, null, 5, 6};
        assertEquals(List.of(1, 3, 5, 6, 2, 4),
                new Solution().preorder(Solution.build(root)));
    }

    @Test
    void ejemplo2() {
        Integer[] root = {1, null, 2, 3, 4, 5, null, null,
                6, 7, null, 8, null, 9, 10, null, null,
                11, null, 12, null, 13, null, null, 14};
        assertEquals(List.of(1, 2, 3, 6, 7, 11, 14,
                        4, 8, 12, 5, 9, 13, 10),
                new Solution().preorder(Solution.build(root)));
    }
}
