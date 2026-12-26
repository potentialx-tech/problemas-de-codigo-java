import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        assertEquals(1, new Solution().numberOfBinaryTreeTopologies(1));
    }

    @Test
    void ejemplo2() {
        assertEquals(5, new Solution().numberOfBinaryTreeTopologies(3));
    }

    @Test
    void ejemplo3() {
        assertEquals(14, new Solution().numberOfBinaryTreeTopologies(4));
    }
}
