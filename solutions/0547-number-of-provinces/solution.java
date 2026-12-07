// Start: 2026-12-07 16:04:53
// End: 2026-12-07 16:18:59

class Solution {
    public int findCircleNum(final int[][] isConnected) {
        final int n = isConnected.length;
        final boolean[] visited = new boolean[n];
        int numOfProvinces = 0;

        for (int i = n - 1; i >= 0; --i) {
            if (visited[i]) {
                continue;
            }
            dfsRecursive(n, isConnected, visited, i);
            ++numOfProvinces;
        }

        return numOfProvinces;
    }

    private static void dfsRecursive(final int n, final int[][] isConnected, final boolean[] visited, final int cur) {
        visited[cur] = true;
        for (int next = n - 1; next >= 0; --next) {
            if (next == cur || isConnected[cur][next] == 0 || visited[next]) {
                continue;
            }
            dfsRecursive(n, isConnected, visited, next);
        }
    }
}
