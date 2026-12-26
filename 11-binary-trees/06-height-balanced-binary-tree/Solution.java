import java.util.*;

public class Solution {
    public static boolean isBalanced(TreeNode root) {
        return altura(root) != -1;
    }

    // postorden: regresa la altura, o -1 si abajo ya hay un desbalance
    static int altura(TreeNode nodo) {
        if (nodo == null) {
            return 0;
        }
        int izq = altura(nodo.left);
        if (izq == -1) {
            return -1;
        }
        int der = altura(nodo.right);
        if (der == -1) {
            return -1;
        }
        if (Math.abs(izq - der) > 1) {
            return -1;
        }
        return 1 + Math.max(izq, der);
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
        System.out.println(isBalanced(arma(3, 9, 20, null, null, 15, 7)));
        TreeNode b = arma(1, 2, 2, 3, 3, null, null, 4, 4);
        System.out.println(isBalanced(b));
        System.out.println(isBalanced(arma()));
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
