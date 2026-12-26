import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    Solution s = new Solution();

    @Test
    void ejemplo1() {
        var res = s.swapPairs(Solution.build(1, 2, 3, 4));
        assertEquals("[2, 1, 4, 3]", Solution.show(res));
    }

    @Test
    void ejemplo2() {
        var res = s.swapPairs(Solution.build(1));
        assertEquals("[1]", Solution.show(res));
    }

    @Test
    void ejemplo3() {
        var res = s.swapPairs(Solution.build(1, 2, 3));
        assertEquals("[2, 1, 3]", Solution.show(res));
    }
}
