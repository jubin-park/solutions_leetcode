// Start: 2026-12-13 20:17:45
// End: 2026-12-13 20:47:28

class Solution {
    public int longestCycle(final int[/* i -> edges[i] */] edges) {
        final int n = edges.length;
        final ArrayList<ArrayList<Integer>> graph = new ArrayList<>(n);
        final ArrayList<ArrayList<Integer>> transposedGraph = new ArrayList<>(n);
        final boolean[] visited = new boolean[n];

        for (int i = 0; i < n; ++i) {
            graph.add(new ArrayList<Integer>(1));
            transposedGraph.add(new ArrayList<Integer>());
        }

        for (int from = 0; from < n; ++from) {
            final int to = edges[from];
            if (to < 0) {
                continue;
            }
            
            graph.get(from).add(to);
            transposedGraph.get(to).add(from);
        }

        final ArrayList<Integer> orders = new ArrayList<>(n);
        for (int from = 0; from < n; ++from) {
            if (!visited[from]) {
                dfsPostOrderRecursive(orders, graph, visited, from);
            }
        }

        clearVisited(visited);

        int maxCycleLength = 0;
        final ArrayList<Integer> scc = new ArrayList<>();

        for (int i = orders.size() - 1; i >= 0; --i) {
            final int node = orders.get(i);
            if (visited[node]) {
                continue;
            }

            dfsPostOrderRecursive(scc, transposedGraph, visited, node);

            maxCycleLength = Integer.max(maxCycleLength, scc.size());

            scc.clear();
        }

        return maxCycleLength <= 1 ? -1 : maxCycleLength;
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

    private static void clearVisited(final boolean[] visited) {
        for (int i = visited.length - 1; i >= 0; --i) {
            visited[i] = false;
        }
    }
}
