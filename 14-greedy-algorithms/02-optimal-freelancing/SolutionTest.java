import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    private final Solution s = new Solution();

    @Test
    void ejemplo1() {
        int[][] jobs = {{1, 5}, {1, 3}, {2, 4}};
        assertEquals(9, s.optimalFreelancing(jobs));
    }

    @Test
    void ejemplo2() {
        int[][] jobs = {{2, 10}, {2, 8}, {1, 9}, {3, 1}};
        assertEquals(20, s.optimalFreelancing(jobs));
    }

    @Test
    void ejemplo3() {
        // ocho trabajos con fecha 10 que pagan de 1 a 8
        int[][] jobs = new int[8][];
        for (int i = 0; i < 8; i++) jobs[i] = new int[]{10, i + 1};
        assertEquals(35, s.optimalFreelancing(jobs));
    }
}
