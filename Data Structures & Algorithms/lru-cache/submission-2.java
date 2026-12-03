class LRUCache {
    static class Node {
        private int key;
        private int val;
        private Node next;
        private Node prev;

        Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> cache;
    private final Node head;
    private final Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new HashMap<>();
        this.head = new Node(-1, -1);
        this.tail = new Node(-1, -1);
        this.tail.prev = this.head;
        this.head.next = this.tail;
    }
    
    public int get(int key) {
        if (!this.cache.containsKey(key)) return -1;

        Node curr = this.cache.get(key);
        unlink(curr);
        moveToMostRecent(curr);

        return curr.val;
    }
    
    public void put(int key, int value) {
        Node node;

        if (this.cache.containsKey(key)) {
            node = this.cache.get(key);
            node.val = value;
            unlink(node);
        } else {
            if (this.cache.size() == this.capacity) {
                removeLeastRecent();
            }

            node = new Node(key, value);
            this.cache.put(key, node);
        }

        moveToMostRecent(node);
    }

    private void unlink(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void moveToMostRecent(Node node) {
        node.next = this.tail;
        node.prev = this.tail.prev;
        this.tail.prev.next = node;
        this.tail.prev = node;
    } 

    private void removeLeastRecent() {
        Node remove = this.head.next;
        this.cache.remove(remove.key);
        this.head.next = remove.next;
        remove.next.prev = this.head;
        remove.next = null;
        remove.prev = null;
    }
}
