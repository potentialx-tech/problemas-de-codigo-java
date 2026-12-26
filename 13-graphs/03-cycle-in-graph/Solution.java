import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class Solution {
    public static boolean canFinish(int n, int[][] prereqs) {
        // grafo: curso previo -> cursos que desbloquea
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        // grado de entrada: previos que le faltan
        int[] inDegree = new int[n];
        for (int[] p : prereqs) {
            graph.get(p[1]).add(p[0]);
            inDegree[p[0]]++;
        }
        // empezamos por los cursos sin requisitos
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }
        int taken = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            taken++;
            for (int next : graph.get(course)) {
                inDegree[next]--;
                if (inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        // si alguno nunca llegó a cero, hay un ciclo
        return taken == n;
    }

    public static void main(String[] args) {
        int[][] ok = {{1, 0}, {2, 1}, {3, 1}};
        int[][] ciclo = {{1, 0}, {0, 1}};
        System.out.println(canFinish(4, ok));
        System.out.println(canFinish(2, ciclo));
    }
}
