// 2026-12-15 23:52:26

class Solution {
    private static final int LIMIT = 1_000_000_000 + 7;

    public int countPaths(final int n, final int[][] roads) {
        final ArrayList<ArrayList<Edge>> graph = new ArrayList<>();
        final long[] minTimes = new long[n];

        for (int i = 0; i < n; ++i) {
            graph.add(new ArrayList<>());
            minTimes[i] = Long.MAX_VALUE;
        }
        for (final int[] road : roads) {
            final int u = road[0];
            final int v = road[1];
            final int time = road[2];
            graph.get(u).add(new Edge(v, time));
            graph.get(v).add(new Edge(u, time));
        }

        final int start = 0;
        final int end = n - 1;

        final long[] ways = new long[n];
        ways[start] = 1L;

        final PriorityQueue<Candidate> open = new PriorityQueue<>();
        minTimes[start] = 0L;

        open.add(new Candidate(start, 0L));

        while (!open.isEmpty()) {
            final Candidate cur = open.poll();

            if (minTimes[cur.dest] < cur.weight) {
                continue;
            }

            for (final Edge next : graph.get(cur.dest)) {
                final long newTime = minTimes[cur.dest] + next.weight;
                if (minTimes[next.dest] > newTime) {
                    minTimes[next.dest] = newTime;
                    ways[next.dest] = ways[cur.dest];
                    open.add(new Candidate(next.dest, newTime));
                } else if (newTime == minTimes[next.dest]) {
                    ways[next.dest] = (ways[next.dest] + ways[cur.dest]) % LIMIT;
                }
            }
        }

        return (int) ways[end];
    }

    static class Edge {
        private final int dest;
        private final int weight;

        public Edge(final int dest, final int weight) {
            this.dest = dest;
            this.weight = weight;
        }
    }

    static class Candidate implements Comparable<Candidate> {
        private final int dest;
        private final long weight;

        public Candidate(final int dest, final long weight) {
            this.dest = dest;
            this.weight = weight;
        }

        @Override
        public int compareTo(final Candidate o) {
            return Long.compare(this.weight, o.weight);
        }
    }
}
