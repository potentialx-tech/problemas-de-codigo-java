import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        char[] chars = "aabbccc".toCharArray();
        assertEquals(6, new Solution().compress(chars));
        assertEquals("a2b2c3", new String(chars, 0, 6));
    }

    @Test
    void ejemplo2() {
        char[] chars = "a".toCharArray();
        assertEquals(1, new Solution().compress(chars));
        assertEquals("a", new String(chars, 0, 1));
    }

    @Test
    void ejemplo3() {
        char[] chars = "abbbbbbbbbbbb".toCharArray();
        assertEquals(4, new Solution().compress(chars));
        assertEquals("ab12", new String(chars, 0, 4));
    }
}
