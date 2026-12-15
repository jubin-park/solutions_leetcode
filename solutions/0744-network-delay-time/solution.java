// Start: 2026-12-15 23:29:14
// End: 2026-12-15 23:49:47

class Solution {
    public int networkDelayTime(final int[][] times, final int n, final int k) {
        final ArrayList<ArrayList<Edge>> graph = new ArrayList<>();
        final int[] minDists = new int[n + 1];

        for (int i = 0; i <= n; ++i) {
            graph.add(new ArrayList<>());
            minDists[i] = Integer.MAX_VALUE;
        }
        for (final int[] time : times) {
            final int u = time[0];
            final int v = time[1];
            final int w = time[2];
            graph.get(u).add(new Edge(v, w));
        }

        final PriorityQueue<Candidate> open = new PriorityQueue<>();
        open.add(new Candidate(k, 0));
        minDists[k] = 0;

        while (!open.isEmpty()) {
            final Candidate cur = open.poll();

            if (cur.weight > minDists[cur.dest]) {
                continue;
            }

            for (final Edge next : graph.get(cur.dest)) {
                final int newDist = minDists[cur.dest] + next.weight;
                if (minDists[next.dest] <= newDist) {
                    continue;
                }

                minDists[next.dest] = newDist;

                open.add(new Candidate(next.dest, newDist));
            }
        }

        int maxElapsed = -1;

        for (int i = n; i > 0; --i) {
            if (Integer.MAX_VALUE == minDists[i]) {
                return -1;
            }
            maxElapsed = Integer.max(maxElapsed, minDists[i]);
        }

        return maxElapsed;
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
        private final int weight;

        public Candidate(final int dest, final int weight) {
            this.dest = dest;
            this.weight = weight;
        }

        @Override
        public int compareTo(final Candidate o) {
            return Integer.compare(this.weight, o.weight);
        }
    }
}
