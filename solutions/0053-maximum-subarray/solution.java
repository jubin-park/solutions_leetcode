// Start: 2026-12-08 14:40:12
// End: 2026-12-08 15:45:04

class Solution {
    public int maxSubArray(final int[] nums) {
        final int[] maxSubSums = new int[nums.length];

        int maxSubSum = nums[0];
        maxSubSums[0] = nums[0];

        for (int i = 1; i < nums.length; ++i) {
            maxSubSums[i] = Integer.max(maxSubSums[i - 1] + nums[i], nums[i]);
            maxSubSum = Integer.max(maxSubSum, maxSubSums[i]);
        }

        return maxSubSum;
    }
}
