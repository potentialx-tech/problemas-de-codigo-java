import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        List<String> r = new Solution().restoreIpAddresses("25525511135");
        assertEquals(Set.of("255.255.11.135", "255.255.111.35"),
                new HashSet<>(r));
    }

    @Test
    void ejemplo2() {
        List<String> r = new Solution().restoreIpAddresses("0000");
        assertEquals(List.of("0.0.0.0"), r);
    }

    @Test
    void ejemplo3() {
        List<String> r = new Solution().restoreIpAddresses("101023");
        assertEquals(Set.of("1.0.10.23", "1.0.102.3", "10.1.0.23",
                "10.10.2.3", "101.0.2.3"), new HashSet<>(r));
        assertEquals(5, r.size());
    }
}
