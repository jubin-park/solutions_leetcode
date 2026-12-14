// Start: 2026-12-14 03:01:41
// Start2: 2026-12-14 13:42:13
// End: 2026-12-14 14:36:24

class Solution {
    public int maximumInvitations(final int[] favorites) {
        final int n = favorites.length;
        final List<List<Integer>> transposedFavorites = new ArrayList<>();
        final boolean[] visited = new boolean[n];

        for (int i = 0; i < n; ++i) {
            transposedFavorites.add(new ArrayList<>());
        }

        for (int from = 0; from < n; ++from) {
            final int to = favorites[from];
            transposedFavorites.get(to).add(from);
        }

        final ArrayList<Integer> orders = new ArrayList<>(n);
        for (int i = 0; i < n; ++i) {
            dfsPostOrderRecursive2(orders, favorites, visited, i);
        }

        for (int i = 0; i < n; ++i) {
            visited[i] = false;
        }

        final ArrayList<Integer> scc = new ArrayList<>();
        final Queue<int[]> queue = new LinkedList<>();
        int maxCycleCount = 0;
        int twoCycleSum = 0;

        for (int i = orders.size() - 1; i >= 0; --i) {
            final int node = orders.get(i);
            if (visited[node]) {
                continue;
            }

            scc.clear();
            dfsPostOrderRecursive(scc, transposedFavorites, visited, node);

            final int count = scc.size();
            if (count == 2) {
                final int len1 = getMaxLength(queue, transposedFavorites, scc.get(0), scc.get(1));
                final int len2 = getMaxLength(queue, transposedFavorites, scc.get(1), scc.get(0));
                twoCycleSum += len1 + len2 + count;

            } else if (count >= 3) {
                maxCycleCount = Integer.max(maxCycleCount, count);
            }
        }

        return Integer.max(twoCycleSum, maxCycleCount);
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

    private static void dfsPostOrderRecursive2(final ArrayList<Integer> outOrders, final int[] edges, final boolean[] visited, final int current) {

        if (visited[current]) {
            return;
        }

        visited[current] = true;

        final int next = edges[current];
        dfsPostOrderRecursive2(outOrders, edges, visited, next);

        outOrders.add(current);
    }

    private static int getMaxLength(final Queue<int[]> queue, final List<List<Integer>> edges, final int start, final int ignore) {
        queue.clear();

        queue.add(new int[]{start, 0});
        int maxLength = 0;

        while (!queue.isEmpty()) {
            final int[] cur = queue.poll();
            final int node = cur[0];
            final int depth = cur[1];

            maxLength = Integer.max(maxLength, depth);

            for (final int prev : edges.get(node)) {
                if (prev == ignore) {
                    continue;
                }

                queue.add(new int[]{prev, depth + 1});
            }
        }

        return maxLength;
    }
}
