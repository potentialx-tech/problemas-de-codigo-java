import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        String[] w1 = {"lemon", "apple", "orange", "grape", "mango"};
        List<String> r = new Solution().wordSubsets(w1,
                new String[]{"e", "o"});
        assertEquals(List.of("lemon", "orange"), r);
    }

    @Test
    void ejemplo2() {
        String[] w1 = {"lemon", "apple", "orange", "grape", "mango"};
        List<String> r = new Solution().wordSubsets(w1,
                new String[]{"p", "e"});
        assertEquals(List.of("apple", "grape"), r);
    }

    @Test
    void ejemplo3() {
        String[] w1 = {"lemon", "apple", "orange", "grape", "mango"};
        List<String> r = new Solution().wordSubsets(w1,
                new String[]{"pp", "ae"});
        assertEquals(List.of("apple"), r);
    }
}
