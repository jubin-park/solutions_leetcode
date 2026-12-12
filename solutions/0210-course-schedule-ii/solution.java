// Start: 2026-12-12 18:11:28
// End: 2026-12-12 18:23:03

class Solution {
    private final static int INIT = 0;
    private final static int BEGIN = 1;
    private final static int END = 2;

    public int[] findOrder(final int numCourses, final int[/* i */][/*(a, b): b -> a*/] prerequisites) {
        final ArrayList<ArrayList<Integer>> graph = new ArrayList<>(numCourses);
        final int[] states = new int[numCourses];

        for (int i = 0; i < numCourses; ++i) {
            graph.add(new ArrayList<Integer>(numCourses));
        }
        
        for (final int[] prerequisite : prerequisites) {
            final int from = prerequisite[1];
            final int to = prerequisite[0];
            graph.get(from).add(to);
        }

        final ArrayList<Integer> orders = new ArrayList<>(numCourses);

        for (int start = 0; start < numCourses; ++start) {
            if (states[start] == INIT && hasCycleRecursive(orders, graph, states, start)) {
                return new int[]{};
            }
        }

        final int[] results = new int[orders.size()];

        int p = results.length - 1;
        int q = 0;

        while (p >= 0) {
            results[p--] = orders.get(q++);
        }

        return results;
    }

    private static boolean hasCycleRecursive(final ArrayList<Integer> outOrders, final ArrayList<ArrayList<Integer>> graph, final int[] states, final int current) {

        states[current] = BEGIN;

        final ArrayList<Integer> neighbors = graph.get(current);
        for (final int next : neighbors) {
            if (states[next] == BEGIN
                || states[next] == INIT && hasCycleRecursive(outOrders, graph, states, next)) {
                return true;
            }
        }

        states[current] = END;

        outOrders.add(current);

        return false;
    }
}
