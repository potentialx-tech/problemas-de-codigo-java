import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        assertEquals(3, Solution.maximumGap(new int[]{3, 6, 9, 1}));
    }

    @Test
    void ejemplo2() {
        assertEquals(0, Solution.maximumGap(new int[]{10}));
    }
}
