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
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode dummy = new ListNode(-10001);
        ListNode curr = dummy;
        ListNode prev = null;
        
        for (ListNode node : lists) {
            if (node == null) continue;
            
            while (node != null && curr != null) {
                if (curr.next == null && curr.val < node.val) {
                    curr.next = node;
                    break;
                }

                if (curr.val >= node.val) {
                    ListNode next = node.next;
                    prev.next = node;
                    node.next = curr;
                    prev = prev.next;
                    node = next;
                } else {
                    prev = curr;
                    curr = curr.next;
                }
            }

            prev = dummy;
            curr = prev.next;
        }

        return dummy.next;
    }
}
