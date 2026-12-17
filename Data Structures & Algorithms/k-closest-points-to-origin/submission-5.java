class MinHeap {
    private final List<int[]> pq;

    public MinHeap(List<int[]> values) {
        pq = new ArrayList<>(values);
        pq.add(0, null);
        heapify();
    }

    private void heapify() {
        int curr = pq.size() / 2;
        while (curr >= 1) {
            int i = curr;
            while (i >= 1) {
                int leftChild = i * 2;
                int rightChild = i * 2 + 1;
                int parent = i;
                if (rightChild < pq.size()
                    && getDistance(pq.get(rightChild)) < getDistance(pq.get(parent))
                    && getDistance(pq.get(rightChild)) < getDistance(pq.get(leftChild))) {
                    int[] temp = pq.get(rightChild);
                    pq.set(rightChild, pq.get(parent));
                    pq.set(parent, temp);
                    i = rightChild;
                } else if (leftChild < pq.size()
                    && getDistance(pq.get(leftChild)) <= getDistance(pq.get(parent))) {
                    int[] temp = pq.get(leftChild);
                    pq.set(leftChild, pq.get(parent));
                    pq.set(parent, temp);
                    i = leftChild;
                } else {
                    break;
                }
            }
            curr--;
        }
    }

    public int[] poll() {
        if (pq.size() == 1) {
            return null;
        }

        if (pq.size() == 2) {
            return pq.removeLast();
        }

        int[] min = pq.get(1);
        pq.set(1, pq.removeLast());
        int i = 1;
        while (i * 2 < pq.size()) {
            int leftChild = i * 2;
            int rightChild = i * 2 + 1;
            int parent = i;
            if (rightChild < pq.size()
                && getDistance(pq.get(rightChild)) < getDistance(pq.get(parent))
                && getDistance(pq.get(rightChild)) < getDistance(pq.get(leftChild))) {
                int[] temp = pq.get(rightChild);
                pq.set(rightChild, pq.get(parent));
                pq.set(parent, temp);
                i = rightChild;
            } else if (leftChild < pq.size()
                && getDistance(pq.get(leftChild)) <= getDistance(pq.get(parent))) {
                int[] temp = pq.get(leftChild);
                pq.set(leftChild, pq.get(parent));
                pq.set(parent, temp);
                i = leftChild;
            } else {
                break;
            }
        }

        return min;
    }

    private int getDistance(int[] p) {
        return ((p[0]) * (p[0])) + ((p[1]) * (p[1]));
    }
}

class Solution {
    public int[][] kClosest(int[][] points, int k) {
        MinHeap heap = new MinHeap(Arrays.asList(points));

        int[][] res = new int[k][2];
        for (int i = 0; i < k; i++) {
            res[i] = heap.poll();
        }

        return res;
    }
}
