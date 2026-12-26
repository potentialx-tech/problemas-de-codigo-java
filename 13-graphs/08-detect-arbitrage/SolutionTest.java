import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    private final Solution s = new Solution();
    private final int[][] dos = {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}};

    @Test
    void ejemplo1() {
        int[][] uno = {{0, 1, 100}, {1, 2, 100}, {2, 0, 100},
                       {1, 3, 600}, {2, 3, 200}};
        assertEquals(700, s.findCheapestPrice(4, uno, 0, 3, 1));
    }

    @Test
    void ejemplo2() {
        assertEquals(200, s.findCheapestPrice(3, dos, 0, 2, 1));
    }

    @Test
    void ejemplo3() {
        assertEquals(500, s.findCheapestPrice(3, dos, 0, 2, 0));
    }
}
