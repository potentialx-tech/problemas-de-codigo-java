class ListNode {
    int val;
    ListNode next;
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

public class Solution {
    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head); // ficticio
        ListNode ahead = dummy, behind = dummy;
        for (int i = 0; i < n; i++) ahead = ahead.next;
        while (ahead.next != null) {
            ahead = ahead.next;
            behind = behind.next;
        }
        behind.next = behind.next.next; // salta el que sobra
        return dummy.next;
    }

    static ListNode lista(int... v) {
        ListNode h = null;
        for (int i = v.length - 1; i >= 0; i--) h = new ListNode(v[i], h);
        return h;
    }

    static void imprimir(ListNode n) {
        StringBuilder sb = new StringBuilder("[");
        for (; n != null; n = n.next)
            sb.append(n.val).append(n.next != null ? ", " : "");
        System.out.println(sb.append("]"));
    }

    public static void main(String[] args) {
        imprimir(removeNthFromEnd(lista(1, 2, 3, 4, 5), 2));
        imprimir(removeNthFromEnd(lista(1), 1));
        imprimir(removeNthFromEnd(lista(1, 2), 1));
    }
}
