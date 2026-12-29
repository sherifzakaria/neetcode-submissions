class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n = intervals.length;
        int count = 0;
        int i = 0;
        Arrays.sort(intervals, Comparator.comparingInt(interval -> interval[0]));

        while (i < n - 1) {
            int end = intervals[i][1];

            while (i < n - 1 && intervals[i + 1][0] < end) {
                end = Math.min(end, intervals[i + 1][1]);
                count++;
                i++;
            }
            i++;
        }

        return count;
    }
}
