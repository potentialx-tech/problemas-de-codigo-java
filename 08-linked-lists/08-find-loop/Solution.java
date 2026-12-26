class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}

public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;          // uno
            fast = fast.next.next;     // dos
            if (slow == fast) {
                // hay ciclo: fase 2
                ListNode finder = head;
                while (finder != slow) {
                    finder = finder.next;
                    slow = slow.next;  // los dos de uno en uno
                }
                return finder;
            }
        }
        return null;
    }

    // une el último nodo con el de índice pos (si pos >= 0)
    static ListNode build(int pos, int... vals) {
        ListNode dummy = new ListNode(0), tail = dummy, target = null;
        for (int i = 0; i < vals.length; i++) {
            tail.next = new ListNode(vals[i]);
            tail = tail.next;
            if (i == pos) target = tail;
        }
        tail.next = target;
        return dummy.next;
    }

    static String describe(ListNode head, ListNode node) {
        if (node == null) return "Sin ciclo";
        int index = 0;
        for (ListNode p = head; p != node; p = p.next) index++;
        return "El ciclo empieza en el índice " + index;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        ListNode a = build(1, 3, 2, 0, -4);
        System.out.println(describe(a, s.detectCycle(a)));
        ListNode b = build(0, 1, 2);
        System.out.println(describe(b, s.detectCycle(b)));
        ListNode c = build(-1, 1);
        System.out.println(describe(c, s.detectCycle(c)));
    }
}
