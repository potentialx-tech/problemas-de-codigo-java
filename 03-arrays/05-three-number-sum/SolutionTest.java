import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class SolutionTest {
    // compara sin depender del orden de las ternas
    static Set<List<Integer>> aSet(List<List<Integer>> ternas) {
        return new HashSet<>(ternas);
    }

    @Test
    void ejemplo1() {
        int[] nums = {-1, 0, 1, 2, -1, -4};
        Set<List<Integer>> exp = Set.of(
            List.of(-1, -1, 2), List.of(-1, 0, 1));
        assertEquals(exp, aSet(Solution.threeSum(nums)));
    }

    @Test
    void ejemplo2() {
        int[] nums = {0, 1, 1};
        assertEquals(Set.of(), aSet(Solution.threeSum(nums)));
    }

    @Test
    void ejemplo3() {
        int[] nums = {0, 0, 0};
        Set<List<Integer>> exp = Set.of(List.of(0, 0, 0));
        assertEquals(exp, aSet(Solution.threeSum(nums)));
    }
}
