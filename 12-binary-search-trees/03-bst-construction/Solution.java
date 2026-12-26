import java.util.*;

public class Solution {
    public static TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) {
            return null;
        }
        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        } else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        } else {
            if (root.left == null) {
                return root.right;
            }
            if (root.right == null) {
                return root.left;
            }
            TreeNode sucesor = root.right;
            while (sucesor.left != null) {
                sucesor = sucesor.left;
            }
            root.val = sucesor.val;
            root.right = deleteNode(root.right, sucesor.val);
        }
        return root;
    }

    public static void main(String[] args) {
        TreeNode a = TreeNode.arma(5, 3, 6, 2, 4, null, 7);
        System.out.println(TreeNode.texto(deleteNode(a, 3)));
        TreeNode b = TreeNode.arma(5, 3, 6, 2, 4, null, 7);
        System.out.println(TreeNode.texto(deleteNode(b, 0)));
        System.out.println(TreeNode.texto(deleteNode(TreeNode.arma(), 0)));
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

    // Lo escribe por niveles, igual que en el enunciado.
    static String texto(TreeNode raiz) {
        List<String> p = new ArrayList<>();
        Queue<TreeNode> cola = new LinkedList<>();
        cola.add(raiz);
        while (!cola.isEmpty()) {
            TreeNode n = cola.poll();
            p.add(n == null ? "null" : String.valueOf(n.val));
            if (n != null) { cola.add(n.left); cola.add(n.right); }
        }
        while (!p.isEmpty() && p.get(p.size() - 1).equals("null"))
            p.remove(p.size() - 1);
        return "[" + String.join(",", p) + "]";
    }
}
