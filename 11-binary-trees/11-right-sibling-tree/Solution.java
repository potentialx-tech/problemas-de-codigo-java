import java.util.*;

public class Solution {
    // BFS por niveles sin cola: el nivel de arriba ya está ligado con next
    public static TreeNode connect(TreeNode root) {
        TreeNode inicio = root;
        while (inicio != null && inicio.left != null) {
            TreeNode nodo = inicio;
            while (nodo != null) {
                // hermanos del mismo padre
                nodo.left.next = nodo.right;
                // primos: right de este padre con left del siguiente
                if (nodo.next != null) {
                    nodo.right.next = nodo.next.left;
                }
                nodo = nodo.next;
            }
            inicio = inicio.left;
        }
        return root;
    }

    // Recorre cada nivel siguiendo next y cierra el nivel con #
    static String porNext(TreeNode root) {
        List<String> partes = new ArrayList<>();
        for (TreeNode fila = root; fila != null; fila = fila.left) {
            for (TreeNode nodo = fila; nodo != null; nodo = nodo.next) {
                partes.add(String.valueOf(nodo.val));
            }
            partes.add("#");
        }
        return "[" + String.join(",", partes) + "]";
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
        System.out.println(porNext(connect(arma(1, 2, 3, 4, 5, 6, 7))));
        System.out.println(porNext(connect(arma())));
    }
}

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode next;

    TreeNode(int val) {
        this.val = val;
    }
}
