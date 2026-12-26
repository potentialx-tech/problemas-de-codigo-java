import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        int[] nums = {3, 2, 1, 5, 6, 4};
        assertEquals(5, new Solution().findKthLargest(nums, 2));
    }

    @Test
    void ejemplo2() {
        int[] nums = {3, 2, 3, 1, 2, 4, 5, 5, 6};
        assertEquals(4, new Solution().findKthLargest(nums, 4));
    }
}
