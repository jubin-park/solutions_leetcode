// Start: 2026-12-11 16:57:10
// Start2: 2026-12-11 20:40:45
// End: 2026-12-11 20:52:04

// https://en.wikipedia.org/wiki/Longest_common_subsequence
// https://velog.io/@emplam27/%EC%95%8C%EA%B3%A0%EB%A6%AC%EC%A6%98-%EA%B7%B8%EB%A6%BC%EC%9C%BC%EB%A1%9C-%EC%95%8C%EC%95%84%EB%B3%B4%EB%8A%94-LCS-%EC%95%8C%EA%B3%A0%EB%A6%AC%EC%A6%98-Longest-Common-Substring%EC%99%80-Longest-Common-Subsequence

class Solution {
    public int longestCommonSubsequence(final String text1, final String text2) {
        final int len1 = text1.length();
        final int len2 = text2.length();
        final int lcs[][] = new int[len1 + 1][len2 + 1];
        int longestLen = 0;

        for (int i = 1; i <= len1; ++i) {
            final char c1 = text1.charAt(i - 1);

            for (int j = 1; j <= len2; ++j) {
                final char c2 = text2.charAt(j - 1);

                if (c1 == c2) {
                    lcs[i][j] = lcs[i - 1][j - 1] + 1;
                } else {
                    lcs[i][j] = Math.max(lcs[i - 1][j], lcs[i][j - 1]);
                }
                longestLen = Math.max(longestLen, lcs[i][j]);
            }
        }

        return longestLen;
    }
}
