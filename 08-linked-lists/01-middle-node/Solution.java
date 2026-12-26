class ListNode {
    int val;
    ListNode next;
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

public class Solution {
    public static ListNode middleNode(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;       // avanza uno
            fast = fast.next.next;  // avanza dos
        }
        return slow;
    }

    static void imprimir(ListNode n) {
        StringBuilder sb = new StringBuilder();
        for (; n != null; n = n.next)
            sb.append(n.val).append(n.next != null ? ", " : "");
        System.out.println(sb);
    }

    public static void main(String[] args) {
        ListNode a = null, b = null;
        for (int v = 5; v >= 1; v--) a = new ListNode(v, a);
        for (int v = 6; v >= 1; v--) b = new ListNode(v, b);
        imprimir(middleNode(a));
        imprimir(middleNode(b));
    }
}
