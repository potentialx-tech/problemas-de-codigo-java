import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

class SolutionTest {
    Solution s = new Solution();

    // el orden de la respuesta no importa: las comparamos ordenadas
    private static String orden(List<List<Integer>> r) {
        List<String> out = new ArrayList<>();
        for (List<Integer> p : r) {
            StringBuilder sb = new StringBuilder();
            for (int x : p) sb.append(x);
            out.add(sb.toString());
        }
        Collections.sort(out);
        return String.join(" ", out);
    }

    @Test
    void ejemplo1() {
        List<List<Integer>> r = s.permute(new int[]{1, 2, 3});
        assertEquals("123 132 213 231 312 321", orden(r));
    }

    @Test
    void ejemplo2() {
        List<List<Integer>> r = s.permute(new int[]{0, 1});
        assertEquals("01 10", orden(r));
    }

    @Test
    void ejemplo3() {
        List<List<Integer>> r = s.permute(new int[]{1});
        assertEquals("1", orden(r));
    }
}
