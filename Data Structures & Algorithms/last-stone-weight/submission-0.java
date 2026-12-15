class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int stone : stones) {
            minHeap.add(stone);
        }
        
        while (minHeap.size() > 1) {
            int x = minHeap.poll();
            int y = minHeap.poll();
            
            if (x == y) continue;

            y -= x;
            minHeap.add(Math.abs(y));
        }

        return minHeap.size() == 0 ? 0 : minHeap.poll();
    }
}
