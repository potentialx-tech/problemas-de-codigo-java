class ListNode {
    int val;
    ListNode next;
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

public class Solution {
    static ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA, b = headB;
        while (a != b) { // mismo nodo, no mismo valor
            a = (a == null) ? headB : a.next;
            b = (b == null) ? headA : b.next;
        }
        return a;
    }

    static ListNode lista(ListNode cola, int... v) {
        ListNode h = cola;
        for (int i = v.length - 1; i >= 0; i--) h = new ListNode(v[i], h);
        return h;
    }

    static void imprimir(ListNode n) {
        System.out.println(n == null ? "No hay intersección"
                : "Intersección en el nodo con valor " + n.val);
    }

    public static void main(String[] args) {
        ListNode c1 = lista(null, 8, 4, 5);
        imprimir(getIntersectionNode(lista(c1, 4, 1), lista(c1, 5, 6, 1)));
        ListNode c2 = lista(null, 2, 4);
        imprimir(getIntersectionNode(lista(c2, 1, 9, 1), lista(c2, 3)));
        ListNode x = lista(null, 2, 6, 4), y = lista(null, 1, 5);
        imprimir(getIntersectionNode(x, y));
    }
}
