// Start: 2026-12-07 16:55:07
// End: 2026-12-07 17:05:53

class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        final int SEA = 0;
        final int ISLAND = 1;

        final int[] offsets = new int[]{0, 0, 1, -1};

        final int height = grid.length;
        final int width = grid[0].length;
        final int gridCount = height * width;
        
        final boolean[] visited = new boolean[gridCount];
        final Queue<Integer> queue = new LinkedList<>();

        int maxArea = 0;

        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                if (grid[y][x] != ISLAND) {
                    continue;
                }

                final int gridId = y * width + x;
                if (visited[gridId]) {
                    continue;
                }

                queue.add(gridId);

                int area = 0;

                while (!queue.isEmpty()) {
                    final int curId = queue.poll();
                    if (visited[curId]) {
                        continue;
                    }

                    visited[curId] = true;

                    ++area;

                    final int curY = curId / width;
                    final int curX = curId % width;
                    
                    for (int i = 0; i < 4; ++i) {
                        final int nextY = curY + offsets[i];
                        final int nextX = curX + offsets[3 - i];
                        if (nextY < 0 || nextX < 0 || nextY >= height || nextX >= width || grid[nextY][nextX] != ISLAND) {
                            continue;
                        }

                        final int nextId = nextY * width + nextX;
                        if (visited[nextId]) {
                            continue;
                        }

                        queue.add(nextId);
                    }
                }

                maxArea = Integer.max(maxArea, area);
            }
        }

        return maxArea;
    }
}
