// Start: 2026-12-07 15:50:36
// End: 2026-12-07 16:04:13

class Solution {
    public boolean validPath(final int n, final int[][/*u, v*/] edges, final int source, final int destination) {
        final ArrayList<ArrayList<Integer>> graph = new ArrayList<>(n);
        final boolean[] discovered = new boolean[n];

        for (int i = n - 1; i >= 0; --i) {
            graph.add(new ArrayList<Integer>());
        }

        for (int i = edges.length - 1; i >= 0; --i) {
            final int u = edges[i][0];
            final int v = edges[i][1];
            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        Stack<Integer> stack = new Stack<>();
        stack.push(source);

        while (!stack.isEmpty()) {
            final int current = stack.pop();
            if (discovered[current]) {
                continue;
            }

            discovered[current] = true;

            for (final int next : graph.get(current)) {
                if (!discovered[next]) {
                    stack.push(next);
                }
            }
        }

        return discovered[destination];
    }
}
