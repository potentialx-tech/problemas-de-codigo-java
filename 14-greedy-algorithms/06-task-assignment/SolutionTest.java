import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

class SolutionTest {
    private final Solution s = new Solution();

    @Test
    void ejemplo1() {
        assertEquals(List.of(List.of(2, 1), List.of(0, 3)),
                s.taskAssignment(2, new int[]{3, 5, 2, 3}));
    }

    @Test
    void ejemplo2() {
        assertEquals(List.of(List.of(3, 5), List.of(0, 1), List.of(2, 4)),
                s.taskAssignment(3, new int[]{3, 5, 4, 2, 4, 6}));
    }

    @Test
    void ejemplo3() {
        assertEquals(List.of(List.of(0, 1)),
                s.taskAssignment(1, new int[]{4, 7}));
    }
}
