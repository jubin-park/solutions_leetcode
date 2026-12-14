// Start: 2026-12-14 14:41:53
// End: 2026-12-14 15:52:01

class Solution {
    public int largestPathValue(final String colors, final int[][] edges) {
        final int n = colors.length();
        final int m = edges.length;
        final int[] colorCounts = new int[26];
        final ArrayList<ArrayList<Integer>> graph = new ArrayList<>(n);
        final ArrayList<ArrayList<Integer>> transposedGraph = new ArrayList<>(n);
        final boolean[] visited = new boolean[n];

        for (int i = 0; i < n; ++i) {
            graph.add(new ArrayList<>());
            transposedGraph.add(new ArrayList<>());
        }

        for (final int[] edge : edges) {
            final int from = edge[0];
            final int to = edge[1];
            if (from == to) {
                return -1;
            }

            graph.get(from).add(to);
            transposedGraph.get(to).add(from);
        }

        final ArrayList<Integer> orders = new ArrayList<>(n);
        for (int i = 0; i < n; ++i) {
            dfsPostOrderRecursive(orders, graph, visited, i);
        }

        clearVisited(visited);

        final ArrayList<Integer> scratch = new ArrayList<>();
        final ArrayList<Integer> scc = new ArrayList<>();
        for (int i = orders.size() - 1; i >= 0; --i) {
            final int node = orders.get(i);
            if (visited[node]) {
                continue;
            }
            
            scratch.clear();
            dfsPostOrderRecursive(scratch, transposedGraph, visited, node);

            if (scratch.size() >= 2) {
                return -1;
            }

            scc.add(scratch.get(0));
        }

        clearVisited(visited);

        final int[][] dp = new int[n][26];
        int maxCountOfColor = 0;

        for (final int cur : scc) {
            final int curColor = colors.charAt(cur) - 'a';
            maxCountOfColor = Integer.max(maxCountOfColor, ++dp[cur][curColor]);

            for (final int next : graph.get(cur)) {
                for (int c = 'z' - 'a'; c >= 0; --c) {
                    dp[next][c] = Integer.max(dp[next][c], dp[cur][c]);
                }
            }
        }

        return maxCountOfColor;
    }

    private static void dfsPostOrderRecursive(final ArrayList<Integer> outOrders, final ArrayList<ArrayList<Integer>> graph, final boolean[] visited, final int current) {

        if (visited[current]) {
            return;
        }

        visited[current] = true;

        for (final int next : graph.get(current)) {
            if (visited[next]) {
                continue;
            }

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
