class Solution {
    public int[][] merge(int[][] intervals) {
        List<int[]> res = new ArrayList<>();
        Arrays.sort(intervals, Comparator.comparingInt(i -> i[0]));
        int i = 0;
        if (intervals.length <= 1) {
            return intervals;
        }
        while (i < intervals.length - 1) {
            if (intervals[i][1] < intervals[i + 1][0]) {
                res.add(intervals[i]);
            } else {
                int start = intervals[i][0];
                int end = intervals[i][1];
                while (i < intervals.length - 1 && end >= intervals[i + 1][0]
                    && start <= intervals[i + 1][1]) {
                    start = Math.min(start, intervals[i + 1][0]);
                    end = Math.max(end, intervals[i + 1][1]);
                    i++;
                }
                res.add(new int[] {start, end});
            }
            i++;
        }

        if (i == intervals.length - 1) {
            res.add(intervals[i]);
        }
        return res.toArray(new int[0][2]);
    }
}
