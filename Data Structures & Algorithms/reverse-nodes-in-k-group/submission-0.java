/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        int counter = 0;
        ListNode curr = head;
        ListNode end = curr;
        ListNode prev = null;

        if (curr == null || !validGroup(head, k)) return head;

        while (curr != null && counter < k) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
            counter ++;
        }

        if (curr != null) {
            ListNode nextStart = reverseKGroup(curr, k);
            end.next = nextStart;
        }

        return prev;
    }

    private boolean validGroup(ListNode head, int k) {
        ListNode curr = head;

        for (int i = 0; i < k; i ++) {
            if (curr == null) return false;
            curr = curr.next;
        }

        return true;
    }
}
