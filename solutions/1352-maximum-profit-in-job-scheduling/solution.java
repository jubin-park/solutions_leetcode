// Start: 2026-12-09 16:18:07
// Start2: 2026-12-10 13:55:23
// End: 2026-12-10 14:38:33

class Solution {
    public int jobScheduling(final int[] startTimes, final int[] endTimes, final int[] profits) {
        final int count = startTimes.length;
        final ArrayList<Schedule> schedules = new ArrayList<>(count);
        final int[] maxProfits = new int[count + 1];
        
        for (int i = 0; i < count; ++i) {
            schedules.add(new Schedule(startTimes[i], endTimes[i], profits[i]));
        }

        schedules.sort(Comparator.comparingInt(Schedule::getStartTime));
    
        for (int i = count - 1; i >= 0; --i) {
            final Schedule cur = schedules.get(i);
            final int nextIndex = Schedule.binarySearch(schedules, cur.endTime);
            final int take = cur.profit + maxProfits[nextIndex];
            final int skip = maxProfits[i + 1];
            maxProfits[i] = Integer.max(take, skip);
        }

        return maxProfits[0];
    }

    class Schedule {
        private final int startTime;
        private final int endTime;
        private final int profit;

        public Schedule(final int startTime, final int endTime, final int profit) {
            this.startTime = startTime;
            this.endTime = endTime;
            this.profit = profit;
        }

        public int getDuration() {
            return this.endTime - this.startTime;
        }

        public int getStartTime()  {
            return this.startTime;
        }

        public int getEndTime() {
            return this.endTime;
        }

        public int getProfit() {
            return this.profit;
        }

        public static int binarySearch(final ArrayList<Schedule> schedules, final int targetTime) {
            int left = 0;
            int right = schedules.size();
            
            while (left < right) {
                final int mid = (left + right) >>> 1;
                final Schedule midSchedule = schedules.get(mid);
                if (midSchedule.startTime >= targetTime) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }

            return left;
        }
    }
}
