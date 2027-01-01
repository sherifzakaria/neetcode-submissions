class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freqs = new int[26];
        for (int i = 0; i < tasks.length; i++) {
            char c = tasks[i];
            freqs[c - 'A']++;
        }
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        for (int i = 0; i < 26; i++) {
            if (freqs[i] > 0) {
                maxHeap.offer(freqs[i]);
            }
        }
        int time = 0;
        Deque<int[]> q = new ArrayDeque<>();
        while (!q.isEmpty() || !maxHeap.isEmpty()) {
            time++;
            Integer freq = maxHeap.poll();
            if (freq != null && freq > 1) {
                q.offer(new int[] {freq - 1, time + n});
            } else if (maxHeap.isEmpty() && !q.isEmpty()) {
                time = q.peek()[1];
            }

            if (!q.isEmpty() && q.peek()[1] <= time) {
                maxHeap.offer(q.poll()[0]);
            }
        }
        return time;
    }
}
