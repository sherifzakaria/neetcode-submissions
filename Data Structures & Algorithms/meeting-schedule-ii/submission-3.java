/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        List<Integer> starts = new ArrayList<>();
        List<Integer> ends = new ArrayList<>();
        for (int i = 0; i < intervals.size(); i++) {
            starts.add(intervals.get(i).start);
            ends.add(intervals.get(i).end);
        }
        Collections.sort(starts);
        Collections.sort(ends);

        int count = 0;
        int res = 0;
        int s = 0, e = 0;

        while (s < intervals.size()) {
            if (starts.get(s) < ends.get(e)) {
                s++;
                count++;
            } else {
                e++;
                count--;
            }
            res = Math.max(res, count);
        }

        return res;
    }
}
