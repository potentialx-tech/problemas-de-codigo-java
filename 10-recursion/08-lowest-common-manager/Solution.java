import java.util.ArrayList;
import java.util.List;

public class Solution {
    static class OrgChart {
        char name;
        List<OrgChart> directReports = new ArrayList<>();
        OrgChart(char name) { this.name = name; }
    }

    static class Info {
        OrgChart manager;
        int count;
        Info(OrgChart manager, int count) {
            this.manager = manager;
            this.count = count;
        }
    }

    public OrgChart getLowestCommonManager(
            OrgChart top, OrgChart reportOne, OrgChart reportTwo) {
        return getInfo(top, reportOne, reportTwo).manager;
    }

    private Info getInfo(
            OrgChart manager, OrgChart reportOne, OrgChart reportTwo) {
        int count = 0;
        for (OrgChart report : manager.directReports) {
            Info info = getInfo(report, reportOne, reportTwo);
            if (info.manager != null) return info;   // ya encontrado
            count += info.count;
        }
        if (manager == reportOne) count++;
        if (manager == reportTwo) count++;
        return new Info(count == 2 ? manager : null, count);
    }

    public static void main(String[] args) {
        OrgChart[] p = new OrgChart[9];
        for (int i = 0; i < 9; i++) p[i] = new OrgChart((char) ('A' + i));
        int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {1, 4},
                         {2, 5}, {2, 6}, {3, 7}, {3, 8}};
        for (int[] e : edges) p[e[0]].directReports.add(p[e[1]]);
        Solution s = new Solution();
        OrgChart a = s.getLowestCommonManager(p[0], p[4], p[8]);
        OrgChart b = s.getLowestCommonManager(p[0], p[7], p[6]);
        OrgChart c = s.getLowestCommonManager(p[0], p[3], p[7]);
        System.out.println(a.name);
        System.out.println(b.name);
        System.out.println(c.name);
    }
}
