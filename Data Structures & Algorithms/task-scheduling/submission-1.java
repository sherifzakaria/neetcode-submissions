class Solution {
    public int leastInterval(char[] tasks, int n) {
        Map<Character, Integer> counts = new HashMap<>();

        for (char task : tasks) {
            counts.put(task, counts.getOrDefault(task, 0) + 1);
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());

        for (int count : counts.values()) {
            maxHeap.offer(count);
        }

        int time = 0;
        Deque<int[]> q = new ArrayDeque<>();

        while (!maxHeap.isEmpty() || !q.isEmpty()) {
            time++;

            if (!maxHeap.isEmpty()) {
                int count = maxHeap.poll() - 1;
                if (count > 0) {
                    q.offer(new int[] {count, time + n});
                }
            } else {
                time = q.peek()[1];
            }

            if (!q.isEmpty() && q.peekFirst()[1] <= time) {
                maxHeap.offer(q.poll()[0]);
            }
        }
        return time;
    }
}
