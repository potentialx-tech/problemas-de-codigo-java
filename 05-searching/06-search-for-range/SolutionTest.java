import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        int[] nums = {5, 7, 7, 8, 8, 10};
        int[] r = new Solution().searchRange(nums, 8);
        assertArrayEquals(new int[]{3, 4}, r);
    }

    @Test
    void ejemplo2() {
        int[] nums = {5, 7, 7, 8, 8, 10};
        int[] r = new Solution().searchRange(nums, 6);
        assertArrayEquals(new int[]{-1, -1}, r);
    }

    @Test
    void ejemplo3() {
        int[] r = new Solution().searchRange(new int[]{}, 0);
        assertArrayEquals(new int[]{-1, -1}, r);
    }
}
