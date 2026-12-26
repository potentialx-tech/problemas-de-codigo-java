import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    Solution s = new Solution();
    Solution.OrgChart[] p = org();

    private Solution.OrgChart[] org() {
        Solution.OrgChart[] p = new Solution.OrgChart[9];
        for (int i = 0; i < 9; i++)
            p[i] = new Solution.OrgChart((char) ('A' + i));
        int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {1, 4},
                         {2, 5}, {2, 6}, {3, 7}, {3, 8}};
        for (int[] e : edges) p[e[0]].directReports.add(p[e[1]]);
        return p;
    }

    @Test
    void ejemplo1() {
        char m = s.getLowestCommonManager(p[0], p[4], p[8]).name;
        assertEquals('B', m);
    }

    @Test
    void ejemplo2() {
        char m = s.getLowestCommonManager(p[0], p[7], p[6]).name;
        assertEquals('A', m);
    }

    @Test
    void ejemplo3() {
        char m = s.getLowestCommonManager(p[0], p[3], p[7]).name;
        assertEquals('D', m);
    }
}
