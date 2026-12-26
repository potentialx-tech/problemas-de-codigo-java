import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        int[] coins = {1, 2, 5};
        assertEquals(3, Solution.coinChange(coins, 11));
    }

    @Test
    void ejemplo2() {
        assertEquals(-1, Solution.coinChange(new int[]{2}, 3));
    }

    @Test
    void ejemplo3() {
        assertEquals(0, Solution.coinChange(new int[]{1}, 0));
    }
}
