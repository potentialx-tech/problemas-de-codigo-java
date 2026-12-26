import java.util.*;

public class Solution {
    public static int closestValue(TreeNode root, double target) {
        int cercano = root.val;
        TreeNode nodo = root;
        while (nodo != null) {
            double dif = Math.abs(nodo.val - target);
            double mejor = Math.abs(cercano - target);
            if (dif < mejor || (dif == mejor && nodo.val < cercano)) {
                cercano = nodo.val;
            }
            nodo = target < nodo.val ? nodo.left : nodo.right;
        }
        return cercano;
    }

    public static void main(String[] args) {
        TreeNode a = TreeNode.arma(4, 2, 5, 1, 3);
        System.out.println(closestValue(a, 3.714286));
        System.out.println(closestValue(TreeNode.arma(1), 4.428571));
        System.out.println(closestValue(a, 3.5));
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
