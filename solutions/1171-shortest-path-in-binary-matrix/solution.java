// Start: 2026-12-07 22:53:30
// End: 2026-12-07 23:29:44

class Solution {
    public int shortestPathBinaryMatrix(final int[][] grid) {
        final int CLEARPATH = 0;

        final int n = grid.length;
        final boolean[][] visited = new boolean[n][n];
        final Queue<Path> queue = new LinkedList<>();

        if (grid[0][0] == CLEARPATH) {
            queue.add(new Path(0, 0, 1));
        }

        while (!queue.isEmpty()) {
            final Path curPath = queue.poll();
            if (curPath.y == n - 1 && curPath.x == n - 1) {
                return curPath.step;
            }
            if (visited[curPath.y][curPath.x]) {
                continue;
            }

            visited[curPath.y][curPath.x] = true;

            for (int oy = -1; oy <= 1; ++oy) {
                final int nextY = curPath.y + oy;
                if (nextY < 0 || nextY >= n) {
                    continue;
                }

                for (int ox = -1; ox <= 1; ++ox) {
                    if (ox == 0 && oy == 0) {
                        continue;
                    }
                    final int nextX = curPath.x + ox;
                    if (nextX < 0 || nextX >= n || visited[nextY][nextX] || grid[nextY][nextX] != CLEARPATH) {
                        continue;
                    }

                    queue.add(new Path(nextX, nextY, curPath.step + 1));
                }
            }
        }

        return -1;
    }

    class Path {
        private int x;
        private int y;
        private int step;

        public Path(int x, int y, int step) {
            this.x = x;
            this.y = y;
            this.step = step;
        }
    }
}
