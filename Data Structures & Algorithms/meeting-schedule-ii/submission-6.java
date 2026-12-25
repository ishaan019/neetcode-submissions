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

        Map<Integer, Integer> events = new TreeMap<>();

        for(Interval i : intervals) {
            int startTime = i.start;
            int endTime = i.end;

            events.put(startTime, events.getOrDefault(startTime, 0) + 1);
            events.put(endTime, events.getOrDefault(endTime, 0) - 1);
        }

        //as treemap is sorted
        //lets see the events in timeline
        int overLap = 0;
        int maxOverLap = 0;

        for(Map.Entry<Integer, Integer> entry : events.entrySet()) {
            overLap += entry.getValue();
            maxOverLap = Math.max(overLap, maxOverLap);
        }

        return maxOverLap;
    }
}
