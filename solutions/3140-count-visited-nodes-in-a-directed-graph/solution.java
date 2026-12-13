// Start: 2026-12-14 02:03:02
// End: 2026-12-14 03:00:10

class Solution {
    public int[] countVisitedNodes(final List<Integer> edges) {
        final int n = edges.size();
        final List<List<Integer>> transposedEdges = new ArrayList<>();
        final boolean[] visited = new boolean[n];

        for (int i = 0; i < n; ++i) {
            transposedEdges.add(new ArrayList<Integer>());
        }

        for (int from = 0; from < n; ++from) {
            final int to = edges.get(from);
            transposedEdges.get(to).add(from);
        }

        final ArrayList<Integer> orders = new ArrayList<>(n);

        for (int i = 0; i < n; ++i) {
            dfsPostOrderRecursive2(orders, edges, visited, i);
        }
        
        for (int i = 0; i < n; ++i) {
            visited[i] = false;
        }

        final int[] answers = new int[n];
        final ArrayList<ArrayList<Integer>> sccs = new ArrayList<>();
        
        for (int i = orders.size() - 1; i >= 0; --i) {
            final int node = orders.get(i);
            if (visited[node]) {
                continue;
            }

            final ArrayList<Integer> scratch = new ArrayList<>();
            dfsPostOrderRecursive(scratch, transposedEdges, visited, node);

            sccs.add(scratch);
        }

        for (int i = sccs.size() - 1; i >= 0; --i) {
            final ArrayList<Integer> scc = sccs.get(i);
            final int firstNode = scc.get(0);

            if (scc.size() > 1) {
                for (final int node : scc) {
                    answers[node] = scc.size();
                }
            } else {
                final int nextNode = edges.get(firstNode);
                answers[firstNode] = answers[nextNode] + 1;
            }
        }

        return answers;
    }

    private static void dfsPostOrderRecursive(final ArrayList<Integer> outOrders, final List<List<Integer>> edges, final boolean[] visited, final int current) {

        if (visited[current]) {
            return;
        }

        visited[current] = true;

        for (final int next : edges.get(current)) {
            dfsPostOrderRecursive(outOrders, edges, visited, next);
        }
        
        outOrders.add(current);
    }

    private static void dfsPostOrderRecursive2(final ArrayList<Integer> outOrders, final List<Integer> edges, final boolean[] visited, final int current) {

        if (visited[current]) {
            return;
        }

        visited[current] = true;

        final int next = edges.get(current);
        dfsPostOrderRecursive2(outOrders, edges, visited, next);

        outOrders.add(current);
    }
}
