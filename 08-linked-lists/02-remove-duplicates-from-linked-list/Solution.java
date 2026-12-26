class ListNode {
    int val;
    ListNode next;
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

public class Solution {
    public static ListNode deleteDuplicates(ListNode head) {
        ListNode current = head;
        while (current != null && current.next != null) {
            if (current.next.val == current.val) {
                current.next = current.next.next; // salta el repetido
            } else {
                current = current.next;
            }
        }
        return head;
    }

    static ListNode lista(int... v) {
        ListNode h = null;
        for (int i = v.length - 1; i >= 0; i--) h = new ListNode(v[i], h);
        return h;
    }

    static void imprimir(ListNode n) {
        StringBuilder sb = new StringBuilder();
        for (; n != null; n = n.next)
            sb.append(n.val).append(n.next != null ? ", " : "");
        System.out.println(sb);
    }

    public static void main(String[] args) {
        imprimir(deleteDuplicates(lista(1, 1, 2)));
        imprimir(deleteDuplicates(lista(1, 1, 2, 3, 3)));
    }
}
