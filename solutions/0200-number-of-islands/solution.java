// Start: 2026-12-07 16:22:33
// End: 2026-12-07 16:50:39

// REMEMBER: do not use wrapping around with nextId, like `final int nextId = currentId + offsets[i] * width + offsets[3 - i]; if (nextId < 0 || nextId >= area) { ... }`
// Instead, check `(0 <= nextY < height) && (0 <= nextX < width)`

class Solution {
    public int numIslands(final char[][] grid) {
        final int[] offsets = new int[]{0, 0, 1, -1};

        final char ISLAND = '1';
        final char WATER = '0';

        final int height = grid.length;
        final int width = grid[0].length;
        final int area = width * height;

        final boolean[] visited = new boolean[area];

        int numOfIslands = 0;

        Queue<Integer> queue = new LinkedList<>();

        for (int y = height - 1; y >= 0; --y) {
            for (int x = width - 1; x >= 0; --x) {
                final int id = y * width + x;
                if (grid[y][x] != ISLAND || visited[id]) {
                    continue;
                }

                queue.add(id);

                while (!queue.isEmpty()) {
                    final int currentId = queue.poll();
                    if (visited[currentId]) {
                        continue;
                    }

                    visited[currentId] = true;

                    final int currentY = currentId / width;
                    final int currentX = currentId % width;

                    for (int i = offsets.length - 1; i >= 0; --i) {
                        final int nextY = currentY + offsets[i];
                        final int nextX = currentX + offsets[3 - i];
                        final int nextId = nextY * width + nextX;
                        if (nextY < 0 || nextX < 0 || nextY >= height || nextX >= width || visited[nextId] || grid[nextY][nextX] != ISLAND) {
                            continue;
                        }
                        queue.add(nextId);   
                    }
                }

                ++numOfIslands;
            }
        }

        return numOfIslands;
    }
}
