import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        int[] r = Solution.sortArray(new int[]{5, 2, 3, 1});
        assertArrayEquals(new int[]{1, 2, 3, 5}, r);
    }

    @Test
    void ejemplo2() {
        int[] r = Solution.sortArray(new int[]{5, 1, 1, 2, 0, 0});
        assertArrayEquals(new int[]{0, 0, 1, 1, 2, 5}, r);
    }
}
