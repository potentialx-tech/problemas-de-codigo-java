public class Solution {
    public static int maxDepth(TreeNode root) {
        // árbol vacío: cero niveles
        if (root == null) {
            return 0;
        }
        // le preguntamos a cada hijo
        int izq = maxDepth(root.left);
        int der = maxDepth(root.right);
        // este nodo suma un nivel
        return 1 + Math.max(izq, der);
    }

    public static void main(String[] args) {
        // 1 -> 2 -> 4 -> 5 es la rama más larga
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.left.right = new TreeNode(5);
        System.out.println("Niveles: " + maxDepth(root));
    }
}
