// Start: 2026-12-16 16:10:08
// End: 2026-12-16 16:32:46

class Graph {
    private static final int INF = 1_000_000_000;

    private final int n;
    private final int[][] sp;
    
    public Graph(final int n, final int[][] edges) {
        this.n = n;
        this.sp = new int[n][n];

        for (int y = 0; y < n; ++y) {
            for (int x = 0; x < n; ++x) {
                if (y != x) {
                    this.sp[y][x] = INF;
                }
            }
        }
        for (final int[] edge : edges) {
            final int from = edge[0];
            final int to = edge[1];
            final int cost = edge[2];
            this.sp[from][to] = cost;
        }

        for (int k = 0; k < n; ++k) {
            for (int y = 0; y < n; ++y) {
                for (int x = 0; x < n; ++x) {
                    this.sp[y][x] = Integer.min(sp[y][x], sp[y][k] + sp[k][x]);
                }
            }
        }
    }
    
    public void addEdge(final int[] edge) {
        final int n = this.n;
        final int from = edge[0];
        final int to = edge[1];
        final int cost = edge[2];

        if (this.sp[from][to] <= cost) {
            return;
        }
        this.sp[from][to] = cost;

        for (int y = 0; y < n; ++y) {
            for (int x = 0; x < n; ++x) {
                this.sp[y][x] = Integer.min(sp[y][x], sp[y][from] + cost + sp[to][x]);
            }
        }
    }
    
    public int shortestPath(final int node1, final int node2) {
        return sp[node1][node2] == INF ? -1 : sp[node1][node2];
    }
}

/**
 * Your Graph object will be instantiated and called as such:
 * Graph obj = new Graph(n, edges);
 * obj.addEdge(edge);
 * int param_2 = obj.shortestPath(node1,node2);
 */
