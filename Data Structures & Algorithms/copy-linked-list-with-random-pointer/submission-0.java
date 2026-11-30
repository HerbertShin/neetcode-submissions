/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Map<Node, Node> memoryMappings = new HashMap<>();

        Node dummy = new Node(0);
        Node deepPtr = dummy; 

        while (head != null) {
            Node newNode = new Node(head.val);
            newNode.random = head.random;
            memoryMappings.put(head, newNode);
            deepPtr.next = newNode;
            deepPtr = newNode;
            head = head.next;
        }

        deepPtr = dummy.next;

        while (deepPtr != null) {
            if (deepPtr.random != null) {
                deepPtr.random = memoryMappings.get(deepPtr.random);
            }

            deepPtr = deepPtr.next;
        }

        return dummy.next;
    }
}
