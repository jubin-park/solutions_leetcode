// [SCC Practice]
// Start: 2026-12-13 19:40:07
// End: 2026-12-13 19:57:58

// [Toplogical Sort Practice]
// Start: 2026-12-12 16:42:02
// End: 2026-12-12 17:44:01

class Solution {
    private final static int SUBMISSION_FIND_CYCLE_IN_LIST = 0x0;
    private final static int SUBMISSION_FIND_CYCLE_IN_MATRIX = 0x1;
    private final static int SUBMISSION_MAKE_SCC_IN_LIST = 0x2;
    private final static int SUBMISSION_TYPE = SUBMISSION_MAKE_SCC_IN_LIST;

    private final static int INIT = 0;
    private final static int BEGIN = 1;
    private final static int END = 2;
    
    public boolean canFinish(final int numCourses, final int[/* i */][/*(a, b): b -> a*/] prerequisites) {
        if (SUBMISSION_TYPE == SUBMISSION_FIND_CYCLE_IN_LIST) {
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



        } else if (SUBMISSION_TYPE == SUBMISSION_FIND_CYCLE_IN_MATRIX) {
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



        } else if (SUBMISSION_TYPE == SUBMISSION_MAKE_SCC_IN_LIST) {
            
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
                    return false;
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
                    return false;
                }

                schedule.add(scc.get(0));
                scc.clear();
            }

            return true;
        }



        return false;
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
