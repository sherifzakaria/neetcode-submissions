class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());

        for (int s : stones) {
            pq.offer(s);
        }

        while (pq.size() > 1) {
            int s1 = pq.poll();
            int s2 = pq.poll();
            if (s1 != s2) {
                pq.offer(s1 - s2);
            }
        }

        return pq.isEmpty() ? 0 : pq.peek();
    }
}
