import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

class SolutionTest {
    // compara sin depender del orden de los grupos
    private static List<List<String>> norm(List<List<String>> g) {
        List<List<String>> out = new ArrayList<>();
        for (List<String> x : g) {
            List<String> c = new ArrayList<>(x);
            Collections.sort(c);
            out.add(c);
        }
        out.sort((a, b) -> a.toString().compareTo(b.toString()));
        return out;
    }

    @Test
    void ejemplo1() {
        List<List<String>> res = Solution.groupAnagrams(
            new String[]{"eat", "tea", "tan", "ate", "nat", "bat"});
        List<List<String>> exp = Arrays.asList(
            Arrays.asList("bat"), Arrays.asList("nat", "tan"),
            Arrays.asList("ate", "eat", "tea"));
        assertEquals(norm(exp), norm(res));
    }

    @Test
    void ejemplo2() {
        String[] strs = {""};
        List<List<String>> res = Solution.groupAnagrams(strs);
        List<List<String>> exp = Arrays.asList(Arrays.asList(""));
        assertEquals(norm(exp), norm(res));
    }

    @Test
    void ejemplo3() {
        String[] strs = {"a"};
        List<List<String>> res = Solution.groupAnagrams(strs);
        List<List<String>> exp = Arrays.asList(Arrays.asList("a"));
        assertEquals(norm(exp), norm(res));
    }
}
