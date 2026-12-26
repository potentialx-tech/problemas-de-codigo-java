import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        assertEquals(0, new Solution().firstUniqChar("programa"));
    }

    @Test
    void ejemplo2() {
        assertEquals(2, new Solution().firstUniqChar("salsas"));
    }

    @Test
    void ejemplo3() {
        assertEquals(-1, new Solution().firstUniqChar("aabb"));
    }
}
