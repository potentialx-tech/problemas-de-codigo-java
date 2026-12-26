import java.util.*;

public class Solution {
    public static boolean isSymmetric(TreeNode root) {
        return espejo(root.left, root.right);
    }

    // DFS en preorden, de dos en dos: compara la pareja y luego baja
    static boolean espejo(TreeNode a, TreeNode b) {
        if (a == null && b == null) {
            return true;
        }
        if (a == null || b == null || a.val != b.val) {
            return false;
        }
        // afuera con afuera, adentro con adentro
        return espejo(a.left, b.right) && espejo(a.right, b.left);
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
        System.out.println(isSymmetric(arma(1, 2, 2, 3, 4, 4, 3)));
        System.out.println(isSymmetric(arma(1, 2, 2, null, 3, null, 3)));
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
