// Start: 2026-12-16 13:35:17
// End: 2026-12-16 13:54:52

class Solution {
    private static final int[] offsets = new int[]{0, 0, 1, -1};

    public int minimumEffortPath(final int[][] heights) {
        final int row = heights.length;
        final int col = heights[0].length;

        final int[][] efforts = new int[row][col];
        for (int y = 0; y < row; ++y) {
            for (int x = 0; x < col; ++x) {
                efforts[y][x] = Integer.MAX_VALUE;
            }
        }

        final PriorityQueue<Candidate> open = new PriorityQueue<>();
        open.add(new Candidate(0, 0, 0));
        efforts[0][0] = 0;

        while (!open.isEmpty()) {
            final Candidate cur = open.poll();

            if (cur.y == row - 1 && cur.x == col - 1) {
                break;
            }
            
            for (int i = offsets.length - 1; i >= 0; --i) {
                final int nextY = cur.y + offsets[i];
                final int nextX = cur.x + offsets[3 - i];

                if (nextY < 0 || nextX < 0 || nextY >= row || nextX >= col) {
                    continue;
                }

                final int delta = Math.abs(heights[nextY][nextX] - heights[cur.y][cur.x]);
                final int nextEffort = Math.max(cur.weight, delta);

                if (efforts[nextY][nextX] > nextEffort) {
                    efforts[nextY][nextX] = nextEffort;
                    open.add(new Candidate(nextY, nextX, nextEffort));
                }
            }
        }

        return efforts[row - 1][col - 1];
    }

    static class Candidate implements Comparable<Candidate> {
        private final int y;
        private final int x;
        private final int weight;

        public Candidate(final int y, final int x, final int weight) {
            this.y = y;
            this.x = x;
            this.weight = weight;
        }

        @Override
        public int compareTo(final Candidate o) {
            return Integer.compare(this.weight, o.weight);
        }
    }
}
