// Start: 2026-12-07 13:24:06
// End: 2026-12-07 14:41:34
//           | isLeaf=false | isLeaf=true
// val=false | X            | false
// val=true  | X            | true

/*
// Definition for a QuadTree node.
class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;

    
    public Node() {
        this.val = false;
        this.isLeaf = false;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node bottomRight) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }
}
*/

class Solution {
    public Node construct(final int[][] grid) {
        return constructPostOrderRecursive(grid, grid.length, 0, 0);
    }

    private Node constructPostOrderRecursive(final int[][] grid, final int n, final int sx, final int sy) {
        if (n <= 1) {
            return new Node(grid[sy][sx] != 0, true);
        }

        final int half = n >>> 1;
        final Node tl = constructPostOrderRecursive(grid, half, sx + 0, sy + 0);
        final Node tr = constructPostOrderRecursive(grid, half, sx + half, sy + 0);
        final Node bl = constructPostOrderRecursive(grid, half, sx + 0, sy + half);
        final Node br = constructPostOrderRecursive(grid, half, sx + half, sy + half);

        final boolean areAllLeaves = tl.isLeaf & tr.isLeaf & bl.isLeaf & br.isLeaf;
        final boolean areAllSame = (tl.val == tr.val && tl.val == bl.val && tl.val == br.val);

        if (areAllLeaves && areAllSame) {
            return new Node(tl.val, areAllLeaves);
        } else {
            return new Node(false, false, tl, tr, bl, br);
        }
    }
}
