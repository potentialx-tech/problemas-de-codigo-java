import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        List<String> r = new Solution().commonChars(new String[] {"bella", "label", "roller"});
        Collections.sort(r);
        assertEquals(List.of("e", "l", "l"), r);
    }

    @Test
    void ejemplo2() {
        List<String> r = new Solution().commonChars(new String[] {"cool", "lock", "cook"});
        Collections.sort(r);
        assertEquals(List.of("c", "o"), r);
    }
}
