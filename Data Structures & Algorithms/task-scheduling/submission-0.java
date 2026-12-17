class Solution {
    public record Task(char task, int remaining, int cooldownEnd) {}

    public int leastInterval(char[] tasks, int n) {
        Map<Character, Integer> freqMap = new HashMap<>();
        PriorityQueue<Task> taskQueue = new PriorityQueue<>((t1, t2) -> Integer.compare(t2.remaining(), t1.remaining()));
        Queue<Task> cooldownQueue = new ArrayDeque<>();

        for (char task : tasks) {
            freqMap.merge(task, 1, Integer::sum);
        }

        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            taskQueue.add(new Task(entry.getKey(), entry.getValue(), 0));
        }

        int cycles = 0;

        while (!taskQueue.isEmpty() || !cooldownQueue.isEmpty()) {
            cycles ++;

            if (!taskQueue.isEmpty()) {
                Task curr = taskQueue.poll();
                int remaining = curr.remaining() - 1;

                if (remaining > 0) {
                    cooldownQueue.add(new Task(curr.task(), remaining, cycles + n));
                }
            }

            while (!cooldownQueue.isEmpty() && cycles >= cooldownQueue.peek().cooldownEnd()) {
                taskQueue.add(cooldownQueue.poll());
            }
        }

        return cycles;
    }
}
