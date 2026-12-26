import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        int[] nums = {1, 1, 1, 2, 2, 3};
        int[] res = Solution.topKFrequent(nums, 2);
        Arrays.sort(res);
        assertArrayEquals(new int[]{1, 2}, res);
    }

    @Test
    void ejemplo2() {
        int[] res = Solution.topKFrequent(new int[]{1}, 1);
        assertArrayEquals(new int[]{1}, res);
    }
}
