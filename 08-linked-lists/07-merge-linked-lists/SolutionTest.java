import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    Solution s = new Solution();

    @Test
    void ejemplo1() {
        var l1 = Solution.build(1, 2, 4);
        var l2 = Solution.build(1, 3, 4);
        String res = Solution.show(s.mergeTwoLists(l1, l2));
        assertEquals("[1, 1, 2, 3, 4, 4]", res);
    }

    @Test
    void ejemplo2() {
        var l1 = Solution.build();
        var l2 = Solution.build();
        String res = Solution.show(s.mergeTwoLists(l1, l2));
        assertEquals("[]", res);
    }

    @Test
    void ejemplo3() {
        var l1 = Solution.build();
        var l2 = Solution.build(0);
        String res = Solution.show(s.mergeTwoLists(l1, l2));
        assertEquals("[0]", res);
    }
}
