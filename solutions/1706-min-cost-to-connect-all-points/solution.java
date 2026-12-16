// Start: 2026-12-17 02:07:06
// End: 2026-12-17 03:20:16

class Solution {
    public int minCostConnectPoints(final int[][] points) {
        final int n = points.length;
        final Edge[] edges = new Edge[((n * (n - 1)) >>> 1)];

        int size = 0;
        for (int i = 0; i < n; ++i) {
            final int[] p1 = points[i];

            for (int j = i + 1; j < n; ++j) {
                final int[] p2 = points[j];

                edges[size++] = new Edge(i, j, distManhattan(p1[0], p1[1], p2[0], p2[1]));
            }
        }

        Arrays.sort(edges);

        final DisjointSet disjointSet = new DisjointSet(points);

        int minCost = 0;

        for (int i = 0; i < edges.length; ++i) {
            final Edge edge = edges[i];
            final int n1 = edge.node1;
            final int n2 = edge.node2;
            final int r1 = disjointSet.find(n1);
            final int r2 = disjointSet.find(n2);
            if (r1 == r2) {
                continue;
            }
            disjointSet.union(n1, n2);
            final int cost = distManhattan(points[n1][0], points[n1][1], points[n2][0], points[n2][1]);
            minCost += cost;
        }

        return minCost;
    }

    private static int distManhattan(final int x1, final int y1, final int x2, final int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    static class Edge implements Comparable<Edge> {
        public final int node1;
        public final int node2;   
        public final int cost;

        public Edge(final int node1, final int node2, final int cost) {
            this.node1 = node1;
            this.node2 = node2;
            this.cost = cost;
        }

        @Override
        public int compareTo(final Edge o) {
            return this.cost - o.cost;
        }
    }

    class DisjointSet {
        private final SetNode[] sets;

        public DisjointSet(final int[][] points) {
            this.sets = new SetNode[points.length];
            for (int i = sets.length - 1; i >= 0; --i) {
                this.sets[i] = new SetNode(i);
            }
        }
        
        public int find(final int id) {
            final SetNode node = this.sets[id];
            final int parentId = node.parent;

            if (parentId == id) {
                return id;
            }

            node.parent = find(node.parent);

            return node.parent;
        }
        
        public void union(final int id1, final int id2) {
            final int root1 = find(id1);
            final int root2 = find(id2);

            if (root1 == root2) {
                return;
            }

            SetNode parent = this.sets[root1];
            SetNode child = this.sets[root2];
            if (parent.size < child.size) {
                final SetNode temp = parent;
                parent = child;
                child = temp;
            }

            child.parent = parent.parent;
            parent.size += child.size;
        }
    }

    class SetNode {
        private int parent;
        private int size;

        public SetNode(final int parent) {
            this.parent = parent;
            this.size = 1;
        }
    }
}
