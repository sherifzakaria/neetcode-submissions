class KthLargest {
    private PriorityQueue<Integer> heap;
    private int size;

    public KthLargest(int k, int[] nums) {
        heap = new PriorityQueue<>();
        size = k;

        for (int num : nums) {
            if (heap.size() < k) {
                heap.add(num);
            } else if (num > heap.peek()) {
                heap.poll();
                heap.add(num);
            }
        }
    }

    public int add(int val) {
        if (heap.size() < size) {
            heap.add(val);
        } else if (val > heap.peek()) {
            heap.poll();
            heap.add(val);
        }
        return heap.peek();
    }
}
