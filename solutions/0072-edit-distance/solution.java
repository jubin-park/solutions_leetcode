// Start: 2026-12-12 02:10:18
// End: 2026-12-12 02:43:55

class Solution {
    public int minDistance(final String word1, final String word2) {
        final int len1 = word1.length();
        final int len2 = word2.length();
        final int[][] minOps = new int[len1 + 1][len2 + 1];

        for (int i = 1; i <= len1; ++i) {
            minOps[i][0] = i;
        }
        for (int i = 1; i <= len2; ++i) {
            minOps[0][i] = i;
        }

        for (int i = 1; i <= len1; ++i) {
            final char c1 = word1.charAt(i - 1);

            for (int j = 1; j <= len2; ++j) {
                final char c2 = word2.charAt(j - 1);

                if (c1 == c2) {
                    minOps[i][j] = minOps[i - 1][j - 1];
                } else {
                    // minOps[i-1][j]: delete
                    // minOps[i][j-1]: insert
                    // minOps[i-1][j-1]: replace
                    minOps[i][j] = 1 + Math.min(Math.min(minOps[i - 1][j], minOps[i][j - 1]), minOps[i - 1][j - 1]);
                }
            }
        }

        return minOps[len1][len2];
    }
}
