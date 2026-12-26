import java.util.*;

public class Solution {
    public static List<String> binaryTreePaths(TreeNode root) {
        List<String> caminos = new ArrayList<>();
        dfs(root, "", caminos);
        return caminos;
    }

    // DFS en preorden: primero el nodo, luego sus hijos
    static void dfs(TreeNode nodo, String camino, List<String> caminos) {
        if (nodo == null) {
            return;
        }
        String actual = camino + nodo.val;
        // una hoja cierra un camino completo
        if (nodo.left == null && nodo.right == null) {
            caminos.add(actual);
            return;
        }
        dfs(nodo.left, actual + "->", caminos);
        dfs(nodo.right, actual + "->", caminos);
    }

    // Arma el árbol desde su recorrido por niveles; null es un hueco.
    static TreeNode arma(Integer... valores) {
        if (valores.length == 0 || valores[0] == null) {
            return null;
        }
        TreeNode raiz = new TreeNode(valores[0]);
        Queue<TreeNode> cola = new ArrayDeque<>();
        cola.add(raiz);
        int i = 1;
        while (i < valores.length) {
            TreeNode nodo = cola.poll();
            if (valores[i] != null) {
                nodo.left = new TreeNode(valores[i]);
                cola.add(nodo.left);
            }
            i++;
            if (i < valores.length && valores[i] != null) {
                nodo.right = new TreeNode(valores[i]);
                cola.add(nodo.right);
            }
            i++;
        }
        return raiz;
    }

    public static void main(String[] args) {
        System.out.println(binaryTreePaths(arma(1, 2, 3, null, 5)));
        System.out.println(binaryTreePaths(arma(1)));
    }
}

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
