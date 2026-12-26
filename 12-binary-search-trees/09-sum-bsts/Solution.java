import java.util.*;

public class Solution {
    static int mejor;

    public static int maxSumBST(TreeNode root) {
        mejor = 0;
        visita(root);
        return mejor;
    }

    // regresa {mínimo, máximo, suma}
    static int[] visita(TreeNode nodo) {
        if (nodo == null) {
            return new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE, 0};
        }
        int[] izq = visita(nodo.left);
        int[] der = visita(nodo.right);
        if (izq[1] < nodo.val && nodo.val < der[0]) {
            int suma = izq[2] + der[2] + nodo.val;
            mejor = Math.max(mejor, suma);
            int min = Math.min(izq[0], nodo.val);
            int max = Math.max(der[1], nodo.val);
            return new int[] {min, max, suma};
        }
        return new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE, 0};
    }

    public static void main(String[] args) {
        TreeNode a = TreeNode.arma(1, 4, 3, 2, 4, 2, 5,
                null, null, null, null, null, null, 4, 6);
        System.out.println(maxSumBST(a));
        System.out.println(maxSumBST(TreeNode.arma(4, 3, null, 1, 2)));
        System.out.println(maxSumBST(TreeNode.arma(-4, -2, -5)));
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
            TreeNode n = cola.poll();
            if (v[i] != null) cola.add(n.left = new TreeNode(v[i]));
            if (i + 1 < v.length && v[i + 1] != null)
                cola.add(n.right = new TreeNode(v[i + 1]));
        }
        return raiz;
    }
}
