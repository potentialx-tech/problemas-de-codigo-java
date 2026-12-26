import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    Solution s = new Solution();

    @Test
    void ejemplo1() {
        int[] arr = {6, 5, 3, 2, 8, 10, 9};
        s.nearlySorted(arr, 3);
        assertArrayEquals(new int[]{2, 3, 5, 6, 8, 9, 10}, arr);
    }

    @Test
    void ejemplo2() {
        int[] arr = {1, 4, 5, 2, 3, 6, 7, 8, 9, 10};
        s.nearlySorted(arr, 2);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, arr);
    }
}
