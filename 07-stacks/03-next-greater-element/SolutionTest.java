import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        assertArrayEquals(new int[]{2, -1, 2},
                Solution.nextGreaterElements(new int[]{1, 2, 1}));
    }

    @Test
    void ejemplo2() {
        assertArrayEquals(new int[]{2, 3, 4, -1, 4},
                Solution.nextGreaterElements(new int[]{1, 2, 3, 4, 3}));
    }
}
