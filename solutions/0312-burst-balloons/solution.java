// Start: 2026-12-11 21:02:02
// Start2: 2026-12-12 01:26:00
// End: 2026-12-12 01:43:53

// https://en.wikipedia.org/wiki/Matrix_chain_multiplication
// https://www.youtube.com/watch?v=qPmPEzzAeow

class Solution {
    public int maxCoins(final int[] nums) {
        final int[] exNums = new int[nums.length + 2];
        for (int i = 0; i < nums.length; ++i) {
            exNums[i + 1] = nums[i];
        }
        exNums[0] = 1;
        exNums[exNums.length - 1] = 1;

        final int[][] maxCoins = new int[exNums.length + 1][exNums.length + 1];

        final int matrixCount = exNums.length - 1;

        for (int len = 1; len < matrixCount; ++len) {
            for (int i = 1; i <= matrixCount - len; ++i) {
                final int j = i + len;
                int maxVal = 0;
                for (int k = i; k < j; ++k) {
                    maxVal = Math.max(maxVal, maxCoins[i][k] + maxCoins[k + 1][j] + exNums[i - 1] * exNums[k] * exNums[j]);
                }
                maxCoins[i][j] = maxVal;
            }
        }

        return maxCoins[1][matrixCount];
    }
}
