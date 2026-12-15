// 2026-12-15 13:16:43

class Solution {
    public int findCheapestPrice(final int n, final int[][] flights, final int src, final int dst, final int k) {

        final ArrayList<ArrayList<Edge>> roads = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            roads.add(new ArrayList<Edge>());
        }

        for (final int[] flight : flights) {
            final int from = flight[0];
            final int to = flight[1];
            final int price = flight[2];
            roads.get(from).add(new Edge(to, price));
        }

        final int[] minStops = new int[n];
        for (int i = minStops.length - 1; i >= 0; --i) {
            minStops[i] = Integer.MAX_VALUE;
        }

        final PriorityQueue<Candidate> open = new PriorityQueue<>();
        open.add(new Candidate(src, 0, 0));

        while (!open.isEmpty()) {
            final Candidate candidate = open.poll();
            final int id = candidate.id;
            final int dist = candidate.weight;
            final int stop = candidate.stop;

            if (id == dst) {
                return dist;
            }

            if (stop > k || stop >= minStops[id]) {
                continue;
            }
            
            minStops[id] = stop;

            for (final Edge next : roads.get(candidate.id)) {
                final int newDist = dist + next.weight;
                open.add(new Candidate(next.id, newDist, stop + 1));
            }
        }

        return -1;
    }

    class Edge {
        public final int id;
        public final int weight;

        public Edge(final int id, final int weight) {
            this.id = id;
            this.weight = weight;
        }
    }

    class Candidate implements Comparable<Candidate> {
        public final int id;
        public final int weight;
        public final int stop;

        public Candidate(final int id, final int weight, final int stop) {
            this.id = id;
            this.weight = weight;
            this.stop = stop;
        }

        @Override
        public int compareTo(final Candidate o) {
            return Integer.compare(this.weight, o.weight);
        }
    }
}
