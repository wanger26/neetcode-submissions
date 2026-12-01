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
    public boolean canAttendMeetings(List<Interval> intervals) {
        intervals.sort((a,b) -> a.start - b.start);

        int prevEnd = -1;
        for(int i = 0; i < intervals.size(); i++) {
            Interval currentMeeting = intervals.get(i);
            if(prevEnd > currentMeeting.start) {
                return false;
            }
            prevEnd = currentMeeting.end;
        }

        return true;
    }
}
