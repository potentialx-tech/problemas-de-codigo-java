import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        String[] words = {"cd", "ac", "dc", "ca", "zz"};
        assertEquals(2, new Solution().maximumNumberOfStringPairs(words));
    }

    @Test
    void ejemplo2() {
        String[] words = {"ab", "ba", "cc"};
        assertEquals(1, new Solution().maximumNumberOfStringPairs(words));
    }

    @Test
    void ejemplo3() {
        String[] words = {"aa", "ab"};
        assertEquals(0, new Solution().maximumNumberOfStringPairs(words));
    }
}
