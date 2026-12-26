import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        List<String> r = new Solution().phoneNumberMnemonics("2");
        assertEquals("a b c", String.join(" ", r));
    }

    @Test
    void ejemplo2() {
        List<String> r = new Solution().phoneNumberMnemonics("23");
        assertEquals("ad ae af bd be bf cd ce cf", String.join(" ", r));
    }

    @Test
    void ejemplo3() {
        List<String> r = new Solution().phoneNumberMnemonics("1905");
        assertEquals(12, r.size());
        assertEquals("1w0j", r.get(0));
        assertEquals("1z0l", r.get(11));
    }
}
