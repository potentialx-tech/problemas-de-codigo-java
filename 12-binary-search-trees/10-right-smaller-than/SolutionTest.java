import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        int[] nums = {5, 2, 6, 1};
        assertEquals(List.of(2, 1, 1, 0), Solution.countSmaller(nums));
    }

    @Test
    void ejemplo2() {
        int[] nums = {-1};
        assertEquals(List.of(0), Solution.countSmaller(nums));
    }

    @Test
    void ejemplo3() {
        int[] nums = {-1, -1};
        assertEquals(List.of(0, 0), Solution.countSmaller(nums));
    }
}
