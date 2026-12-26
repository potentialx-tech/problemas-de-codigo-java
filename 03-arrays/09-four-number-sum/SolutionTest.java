import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        int[] nums = {1, 0, -1, 0, -2, 2};
        List<List<Integer>> r = new Solution().fourSum(nums, 0);
        assertEquals(3, r.size());
        assertEquals(Set.of(List.of(-2, -1, 1, 2), List.of(-2, 0, 0, 2),
                List.of(-1, 0, 0, 1)), new HashSet<>(r));
    }

    @Test
    void ejemplo2() {
        int[] nums = {2, 2, 2, 2, 2};
        List<List<Integer>> r = new Solution().fourSum(nums, 8);
        assertEquals(List.of(List.of(2, 2, 2, 2)), r);
    }
}
