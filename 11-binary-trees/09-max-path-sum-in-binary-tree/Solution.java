import java.util.*;

public class Solution {
    static int mejor;

    public static int maxPathSum(TreeNode root) {
        mejor = Integer.MIN_VALUE;
        ganancia(root);
        return mejor;
    }

    // postorden: lo mejor que este nodo le puede ofrecer a su padre
    static int ganancia(TreeNode nodo) {
        if (nodo == null) {
            return 0;
        }
        // una rama negativa no ayuda: mejor no tomarla
        int izq = Math.max(0, ganancia(nodo.left));
        int der = Math.max(0, ganancia(nodo.right));
        // el camino que da la vuelta en este nodo
        mejor = Math.max(mejor, nodo.val + izq + der);
        return nodo.val + Math.max(izq, der);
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
        System.out.println(maxPathSum(arma(1, 2, 3)));
        TreeNode b = arma(-10, 9, 20, null, null, 15, 7);
        System.out.println(maxPathSum(b));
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
