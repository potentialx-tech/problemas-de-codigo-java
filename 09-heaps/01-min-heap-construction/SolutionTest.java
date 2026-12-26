import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        var res = Solution.run(3, new int[]{4, 5, 8, 2}, 3, 5, 10, 9, 4);
        assertEquals(List.of(4, 5, 5, 8, 8), res);
    }

    @Test
    void ejemplo2() {
        var res = Solution.run(4, new int[]{7, 7, 7, 7, 8, 3}, 2, 10, 9, 9);
        assertEquals(List.of(7, 7, 7, 8), res);
    }
}
