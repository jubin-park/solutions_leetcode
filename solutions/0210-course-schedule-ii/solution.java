// [SCC Practice]
// Start: 2026-12-13 20:02:00
// End: 2026-12-13 20:13:13

// [Toplogical Sort Practice]
// Start: 2026-12-12 18:11:28
// End: 2026-12-12 18:23:03

class Solution {
    private final static boolean SUBMISSION_SCC = true;

    private final static int INIT = 0;
    private final static int BEGIN = 1;
    private final static int END = 2;

    public int[] findOrder(final int numCourses, final int[/* i */][/*(a, b): b -> a*/] prerequisites) {

        if (SUBMISSION_SCC) {

            final ArrayList<ArrayList<Integer>> graph = new ArrayList<>(numCourses);
            final ArrayList<ArrayList<Integer>> graphTransposed = new ArrayList<>(numCourses);
            final boolean[] visited = new boolean[numCourses];

            for (int i = 0; i < numCourses; ++i) {
                graph.add(new ArrayList<Integer>());
                graphTransposed.add(new ArrayList<Integer>());
            }

            for (final int[] edge : prerequisites) {
                final int from = edge[1];
                final int to = edge[0];
                if (from == to) {
                    return new int[]{};
                }
                graph.get(from).add(to);
                graphTransposed.get(to).add(from);
            }

            final ArrayList<Integer> orders = new ArrayList<>();

            for (int i = 0; i < numCourses; ++i) {
                dfsPostOrderRecursive(orders, graph, visited, i);
            }

            clearVisited(visited);

            final ArrayList<Integer> schedule = new ArrayList<>();
            final ArrayList<Integer> scc = new ArrayList<>();

            for (int i = orders.size() - 1; i >= 0; --i) {
                final int course = orders.get(i);
                if (visited[course]) {
                    continue;
                }

                dfsPostOrderRecursive(scc, graphTransposed, visited, course);
                if (scc.size() != 1) {
                    return new int[]{};
                }

                schedule.add(scc.get(0));
                scc.clear();
            }

            final int[] results = new int[schedule.size()];
            for (int i = 0; i < results.length; ++i) {
                results[i] = schedule.get(i);
            }

            return results;



        } else {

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

    private static void clearVisited(final boolean[] visited) {
        for (int i = visited.length - 1; i >= 0; --i) {
            visited[i] = false;
        }
    }

    private static void dfsPostOrderRecursive(final ArrayList<Integer> outOrders, final ArrayList<ArrayList<Integer>> graph, final boolean[] visited, final int current) {

        if (visited[current]) {
            return;
        }

        visited[current] = true;

        for (final int next : graph.get(current)) {
            dfsPostOrderRecursive(outOrders, graph, visited, next);
        }

        outOrders.add(current);
    }
}
