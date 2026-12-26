class ListNode {
    int val;
    ListNode next;
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

public class Solution {
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0, null), tail = dummy; // ficticio
        int carry = 0;
        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;
            if (l1 != null) { sum += l1.val; l1 = l1.next; }
            if (l2 != null) { sum += l2.val; l2 = l2.next; }
            carry = sum / 10;
            tail.next = new ListNode(sum % 10, null);
            tail = tail.next;
        }
        return dummy.next;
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
        imprimir(addTwoNumbers(lista(2, 4, 3), lista(5, 6, 4)));
        imprimir(addTwoNumbers(lista(0), lista(0)));
        imprimir(addTwoNumbers(lista(9, 9, 9, 9, 9, 9, 9),
                lista(9, 9, 9, 9)));
    }
}
