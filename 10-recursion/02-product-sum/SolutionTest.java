import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        List<Object> array = List.of(1, List.of(2, 3), 4);
        assertEquals(15, new Solution().productSum(array));
    }

    @Test
    void ejemplo2() {
        List<Object> array = List.of(List.of(1, List.of(2)), 3);
        assertEquals(17, new Solution().productSum(array));
    }

    @Test
    void ejemplo3() {
        List<Object> array = List.of(2, List.of(-1, List.of(4)), 3);
        assertEquals(27, new Solution().productSum(array));
    }
}
