// Start: 2026-12-16 15:49:09
// End: 2026-12-16 16:08:27

class Solution {
    public int findTheCity(final int n, final int[][] edges, final int distanceThreshold) {
        final int[][] sp = new int[n][n];
        final int INF = 1_000_000_000;

        for (int y = 0; y < n; ++y) {
            for (int x = 0; x < n; ++x) {
                if (x != y) {
                    sp[y][x] = INF;
                }
            }
        }

        for (final int[] edge : edges) {
            final int from = edge[0];
            final int to = edge[1];
            final int weight = edge[2];
            sp[from][to] = weight;
            sp[to][from] = weight;
        }

        for (int k = 0; k < n; ++k) {
            for (int y = 0; y < n; ++y) {
                for (int x = 0; x < n; ++x) {
                    sp[y][x] = Integer.min(sp[y][x], sp[y][k] + sp[k][x]);
                }
            }
        }

        int minCount = Integer.MAX_VALUE;
        int city = -1;

        for (int y = 0; y < n; ++y) {
            int count = 0;
            for (int x = 0; x < n; ++x) {
                if (x != y && sp[y][x] <= distanceThreshold) {
                    ++count;
                }
            }

            if (minCount >= count) {
                minCount = count;
                city = y;
            }
        }

        return city;
    }
}
