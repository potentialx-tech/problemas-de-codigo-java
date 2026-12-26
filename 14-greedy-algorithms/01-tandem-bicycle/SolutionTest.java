import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    private final Solution s = new Solution();

    @Test
    void ejemplo1() {
        assertEquals(7, s.tandemBicycle(new int[]{1, 4}, new int[]{2, 3}, true));
    }

    @Test
    void ejemplo2() {
        assertEquals(15, s.tandemBicycle(new int[]{3, 6, 1}, new int[]{5, 2, 4}, true));
    }

    @Test
    void ejemplo3() {
        assertEquals(12, s.tandemBicycle(new int[]{3, 6, 1}, new int[]{5, 2, 4}, false));
    }
}
