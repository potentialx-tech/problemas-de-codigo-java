import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        int[] shifts = {3, 5, 9};
        assertEquals("rpl", new Solution().shiftingLetters("abc", shifts));
    }

    @Test
    void ejemplo2() {
        int[] shifts = {1, 2, 3};
        assertEquals("gfd", new Solution().shiftingLetters("aaa", shifts));
    }
}
