import java.util.*;

public class Solution {
    public static TreeNode lowestCommonAncestor(
            TreeNode root, TreeNode p, TreeNode q) {
        TreeNode nodo = root;
        while (nodo != null) {
            if (p.val < nodo.val && q.val < nodo.val) {
                nodo = nodo.left;
            } else if (p.val > nodo.val && q.val > nodo.val) {
                nodo = nodo.right;
            } else {
                return nodo;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        TreeNode a = TreeNode.arma(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5);
        TreeNode d = TreeNode.busca(a, 2);
        TreeNode o = TreeNode.busca(a, 8), c = TreeNode.busca(a, 4);
        System.out.println(lowestCommonAncestor(a, d, o).val);
        System.out.println(lowestCommonAncestor(a, d, c).val);
        TreeNode b = TreeNode.arma(2, 1);
        System.out.println(lowestCommonAncestor(b, b, b.left).val);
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

    // Busca en el árbol de búsqueda el nodo con ese valor.
    static TreeNode busca(TreeNode n, int v) {
        while (n != null && n.val != v) n = v < n.val ? n.left : n.right;
        return n;
    }
}
