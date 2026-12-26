class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}

public class Solution {
    public boolean isPalindrome(ListNode head) {
        // 1. la mitad: rápido y lento
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        // 2. invertimos la segunda mitad
        ListNode secondHalf = reverse(slow);
        // 3. comparamos en paralelo
        boolean palindrome = true;
        ListNode left = head, right = secondHalf;
        while (right != null) {
            if (left.val != right.val) {
                palindrome = false;
                break;
            }
            left = left.next;
            right = right.next;
        }
        reverse(secondHalf);   // dejamos la lista como estaba
        return palindrome;
    }

    private ListNode reverse(ListNode node) {
        ListNode prev = null;
        while (node != null) {
            ListNode next = node.next;
            node.next = prev;
            prev = node;
            node = next;
        }
        return prev;
    }

    static ListNode build(int... vals) {
        ListNode dummy = new ListNode(0), tail = dummy;
        for (int v : vals) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.isPalindrome(build(1, 2, 2, 1)));
        System.out.println(s.isPalindrome(build(1, 2)));
        System.out.println(s.isPalindrome(build(1, 2, 3, 2, 1)));
    }
}
