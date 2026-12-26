import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        int[] res = Solution.twoSum(new int[]{2, 7, 11, 15}, 9);
        assertArrayEquals(new int[]{0, 1}, res);
    }

    @Test
    void ejemplo2() {
        int[] res = Solution.twoSum(new int[]{3, 2, 4}, 6);
        assertArrayEquals(new int[]{1, 2}, res);
    }

    @Test
    void ejemplo3() {
        int[] res = Solution.twoSum(new int[]{3, 3}, 6);
        assertArrayEquals(new int[]{0, 1}, res);
    }
}
