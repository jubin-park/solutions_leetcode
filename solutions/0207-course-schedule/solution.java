// Start: 2026-12-12 16:42:02
// End: 2026-12-12 17:44:01

class Solution {
    private final static boolean USE_LIST_GRAPH = true;

    private final static int INIT = 0;
    private final static int BEGIN = 1;
    private final static int END = 2;
    
    public boolean canFinish(final int numCourses, final int[/* i */][/*(a, b): b -> a*/] prerequisites) {
        if (USE_LIST_GRAPH) {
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

            for (int start = 0; start < numCourses; ++start) {
                if (states[start] == INIT && hasCycleRecursive(graph, states, start)) {
                    return false;
                }
            }

            return true;

        } else {
            final boolean[][] graph = new boolean[numCourses][numCourses];
            final int[] states = new int[numCourses];

            for (final int[] prerequisite : prerequisites) {
                final int from = prerequisite[1];
                final int to = prerequisite[0];
                graph[from][to] = true;
            }

            for (int start = 0; start < numCourses; ++start) {
                if (states[start] == INIT && hasCycleRecursive(numCourses, graph, states, start)) {
                    return false;
                }
            }

            return true;
        }
    }

    private static boolean hasCycleRecursive(final ArrayList<ArrayList<Integer>> graph, final int[] states, final int current) {

        states[current] = BEGIN;

        final ArrayList<Integer> neighbors = graph.get(current);
        for (final int next : neighbors) {
            if (states[next] == BEGIN) {
                return true;
            }

            if (states[next] == INIT && hasCycleRecursive(graph, states, next)) {
                return true;
            }
        }

        states[current] = END;

        return false;
    }

    private static boolean hasCycleRecursive(final int n, final boolean[][] graph, final int[] states, final int current) {

        states[current] = BEGIN;

        final boolean[] neighbors = graph[current];
        for (int next = 0; next < n; ++next) {
            if (!neighbors[next]) {
                continue;
            }
        
            if (states[next] == BEGIN) {
                return true;
            }

            if (states[next] == INIT && hasCycleRecursive(n, graph, states, next)) {
                return true;
            }
        }

        states[current] = END;

        return false;
    }
}
