class KthLargest {
    private final PriorityQueue<Integer> minHeap;
    private final Integer k;

    public KthLargest(int k, int[] nums) {
        minHeap = new PriorityQueue();
        this.k = k;

        for (int num : nums) {
            minHeap.add(num);
        }    

        while (minHeap.size() > k) {
            minHeap.poll();
        }
    }
    
    public int add(int val) {
        minHeap.add(val);

        while (minHeap.size() > k) {
            minHeap.poll();
        }

        return minHeap.peek();
    }
}
