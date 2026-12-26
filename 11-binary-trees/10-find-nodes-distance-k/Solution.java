import java.util.*;

public class Solution {
    private Map<TreeNode, TreeNode> padre;

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        padre = new HashMap<>();   // DFS: el padre de cada nodo
        anotaPadres(root, null);
        // BFS: un nivel por cada paso de distancia
        Queue<TreeNode> cola = new ArrayDeque<>();
        Set<TreeNode> vistos = new HashSet<>();
        cola.add(target);
        vistos.add(target);
        for (int d = 0; d < k && !cola.isEmpty(); d++) {
            // un nivel completo en cada vuelta
            for (int n = cola.size(); n > 0; n--) {
                TreeNode nodo = cola.poll();
                TreeNode[] tres = {nodo.left, nodo.right, padre.get(nodo)};
                for (TreeNode vecino : tres) {
                    if (vecino != null && vistos.add(vecino)) {
                        cola.add(vecino);
                    }
                }
            }
        }
        List<Integer> resultado = new ArrayList<>();
        for (TreeNode nodo : cola) resultado.add(nodo.val);
        return resultado;
    }

    void anotaPadres(TreeNode nodo, TreeNode desde) {
        if (nodo == null) return;
        padre.put(nodo, desde);
        anotaPadres(nodo.left, nodo);
        anotaPadres(nodo.right, nodo);
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        TreeNode a = TreeNode.arma(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
        System.out.println(s.distanceK(a, TreeNode.busca(a, 5), 2));
        TreeNode b = TreeNode.arma(1);
        System.out.println(s.distanceK(b, TreeNode.busca(b, 1), 3));
    }
}

class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
    }

    // Arma el árbol con su lista por niveles; null es un hueco.
    static TreeNode arma(Integer... v) {
        if (v.length == 0 || v[0] == null) return null;
        TreeNode raiz = new TreeNode(v[0]);
        Queue<TreeNode> cola = new ArrayDeque<>();
        cola.add(raiz);
        for (int i = 1; i < v.length; i += 2) {
            TreeNode nodo = cola.poll();
            if (v[i] != null) cola.add(nodo.left = new TreeNode(v[i]));
            if (i + 1 < v.length && v[i + 1] != null)
                cola.add(nodo.right = new TreeNode(v[i + 1]));
        }
        return raiz;
    }

    // Busca el nodo con ese valor (en los ejemplos no se repiten).
    static TreeNode busca(TreeNode n, int valor) {
        if (n == null || n.val == valor) return n;
        TreeNode izq = busca(n.left, valor);
        return izq != null ? izq : busca(n.right, valor);
    }
}
