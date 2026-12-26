import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        Solution s = new Solution();
        assertEquals(1, s.fib(2));
        assertEquals(1, s.fibMemo(2, new int[3]));
    }

    @Test
    void ejemplo2() {
        Solution s = new Solution();
        assertEquals(2, s.fib(3));
        assertEquals(2, s.fibMemo(3, new int[4]));
    }

    @Test
    void ejemplo3() {
        Solution s = new Solution();
        assertEquals(3, s.fib(4));
        assertEquals(3, s.fibMemo(4, new int[5]));
    }
}
