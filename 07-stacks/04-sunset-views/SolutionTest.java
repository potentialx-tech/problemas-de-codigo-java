import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        assertArrayEquals(new int[]{0, 2, 3},
                Solution.findBuildings(new int[]{4, 2, 3, 1}));
    }

    @Test
    void ejemplo2() {
        assertArrayEquals(new int[]{0, 1, 2, 3},
                Solution.findBuildings(new int[]{4, 3, 2, 1}));
    }

    @Test
    void ejemplo3() {
        assertArrayEquals(new int[]{3},
                Solution.findBuildings(new int[]{1, 3, 2, 4}));
    }
}
