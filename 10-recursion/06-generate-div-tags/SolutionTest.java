import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        List<String> r = new Solution().generateDivTags(1);
        assertEquals(List.of("<div></div>"), r);
    }

    @Test
    void ejemplo2() {
        List<String> r = new Solution().generateDivTags(2);
        assertEquals(2, r.size());
        assertTrue(r.contains("<div><div></div></div>"));
        assertTrue(r.contains("<div></div><div></div>"));
    }

    @Test
    void ejemplo3() {
        List<String> r = new Solution().generateDivTags(3);
        assertEquals(5, r.size());
        assertTrue(r.contains("<div><div><div></div></div></div>"));
        assertTrue(r.contains("<div></div><div></div><div></div>"));
    }
}
