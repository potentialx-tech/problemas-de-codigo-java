public class Solution {
    public static ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next; // guarda el resto
            curr.next = prev;          // voltea la flecha
            prev = curr;               // avanza prev
            curr = next;               // avanza curr
        }
        return prev; // la nueva cabeza
    }

    static void imprimir(ListNode head) {
        StringBuilder sb = new StringBuilder();
        for (ListNode n = head; n != null; n = n.next) {
            sb.append(n.val);
            if (n.next != null) sb.append(" -> ");
        }
        System.out.println(sb);
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        ListNode n = head;
        for (int v = 2; v <= 5; v++) {
            n.next = new ListNode(v);
            n = n.next;
        }
        imprimir(head);
        imprimir(reverseList(head));
    }

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }
}
