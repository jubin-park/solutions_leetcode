// Start: 2026-12-12 18:25:48
// End: 2026-12-12 19:26:37

class Solution {
    public int minimumTime(final int n, final int[][] relations, final int[] times) {
        final ArrayList<ArrayList<Integer>> daGraph = new ArrayList<>(n + 1);
        final int[] indegrees = new int[n + 1];

        for (int i = n; i >= 0; --i) {
            daGraph.add(new ArrayList<Integer>());
        }

        for (final int[] relation : relations) {
            final int prevCourse = relation[0];
            final int nextCourse = relation[1];
            daGraph.get(prevCourse).add(nextCourse);
            ++indegrees[nextCourse];
        }
    
        final ArrayList<Integer> starts = new ArrayList<Integer>(n);
        for (int i = 1; i <= n; ++i) {
            if (indegrees[i] == 0) {
                starts.add(i);
            }
        }

        final int[] minMonths = new int[n + 1];
        for (final int start : starts) {
            dfsPostOrderRecursive(minMonths, daGraph, times, start);
        }

        int totalMonth = 0;
        for (final int month : minMonths) {
            totalMonth = Math.max(totalMonth, month);
        }

        return totalMonth;
    }

    private static int dfsPostOrderRecursive(final int[] outMinMonths, final ArrayList<ArrayList<Integer>> daGraph, final int[] times, final int current) {

        if (outMinMonths[current] != 0) {
            return outMinMonths[current];
        }

        int maxPrevMonth = 0;
        for (final int next : daGraph.get(current)) {
            maxPrevMonth = Math.max(maxPrevMonth, dfsPostOrderRecursive(outMinMonths, daGraph, times, next));
        }

        outMinMonths[current] = maxPrevMonth + times[current - 1];
        return outMinMonths[current];
    }
}
