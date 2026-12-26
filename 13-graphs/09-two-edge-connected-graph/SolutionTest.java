import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.*;
import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        var red = Solution.aristas(0, 1, 1, 2, 2, 0, 1, 3);
        var r = new Solution().criticalConnections(4, red);
        assertEquals(1, r.size());
        assertEquals(Set.of(1, 3), new HashSet<>(r.get(0)));
    }

    @Test
    void ejemplo2() {
        var red = Solution.aristas(0, 1);
        var r = new Solution().criticalConnections(2, red);
        assertEquals(1, r.size());
        assertEquals(Set.of(0, 1), new HashSet<>(r.get(0)));
    }
}
