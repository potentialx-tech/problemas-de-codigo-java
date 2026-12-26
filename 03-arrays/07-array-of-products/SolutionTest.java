import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        int[] nums = {1, 2, 3, 4};
        int[] res = Solution.productExceptSelf(nums);
        assertArrayEquals(new int[]{24, 12, 8, 6}, res);
    }

    @Test
    void ejemplo2() {
        int[] nums = {-1, 1, 0, -3, 3};
        int[] res = Solution.productExceptSelf(nums);
        assertArrayEquals(new int[]{0, 0, 9, 0, 0}, res);
    }
}
