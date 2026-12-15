class KthLargest {
    private final PriorityQueue<Integer> maxHeap;
    private final Integer k;

    public KthLargest(int k, int[] nums) {
        this.k = k;

        maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int num : nums) {
            maxHeap.add(num);
        }
    }
    
    public int add(int val) {
        maxHeap.add(val);

        int[] temp = new int[k];

        for (int i = 0; i < k; i ++) {
            temp[i] = maxHeap.poll();
        }

        for (int num : temp) {
            maxHeap.add(num);
        }
        
        return temp[k - 1];
    }
}
