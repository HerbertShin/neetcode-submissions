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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode p1 = l1;
        ListNode p2 = l2;
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy; 

        while (p1 != null && p2 != null) {
            int sum = p1.val + p2.val;
            ListNode sumNode = new ListNode(sum);

            if (sum > 9) {
                int remainder = sum % 10;

                sumNode.val = remainder;

                if (p1.next == null && p2.next == null) {
                    ListNode carryOverNode = new ListNode(1);
                    sumNode.next = carryOverNode;
                } else if (p1.next != null) {
                    p1.next.val += 1;
                } else {
                    p2.next.val += 1;
                }
            }
            
            p2 = p2.next;
            p1 = p1.next;
            curr.next = sumNode;
            curr = sumNode;
        }

        while (p1 != null) {
            if (p1.val > 9) {
                curr.next = new ListNode(p1.val % 10);

                if (p1.next != null) {
                    p1.next.val += 1;
                } else {
                    curr = curr.next;
                    curr.next = new ListNode(1);
                }
            } else {
                curr.next = new ListNode(p1.val);
            }

            curr = curr.next;
            p1 = p1.next;
        }

        while (p2 != null) {
            if (p2.val > 9) {
                curr.next = new ListNode(p2.val % 10);

                if (p2.next != null) {
                    p2.next.val += 1;
                } else {
                    curr = curr.next;
                    curr.next = new ListNode(1);
                }
            } else {
                curr.next = new ListNode(p2.val);
            }
            
            curr = curr.next;
            p2 = p2.next;
        }

        return dummy.next;
    }
}
