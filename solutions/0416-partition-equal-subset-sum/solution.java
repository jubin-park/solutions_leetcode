// Start: 2026-12-08 01:46:23
// Start2: 2026-12-08 13:39:33
// End: 2026-12-08 14:02:49

// Key Idea:
// - sum = sum(nums)
// - if sum is odd number, return false -> 같은 수 2개를 더하면 절대로 홀수가 나올 수 없기 때문
// - halfSum = sum / 2
// - if nums[i] > halfSum, return false -> 요소 중에 half보다 크다면 절대로 구할 수 없음
// - 1. nums[i][subSum] = nums[i - 1][subSum] (if nums[i - 1][sumSub] == true)
// - 2. nums[i][subSum] = nums[i - 1][halfSum - subSum] (if halfSum - subSum >= 0)
// - if nums[i][halfSum] is true, return true -> 도중에 찾으면 true
// - else return false -> for문이 끝나고도 못찾으면 false

class Solution {
    public boolean canPartition(final int[] nums) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }

        if ((sum & 1) != 0) {
            return false;
        }

        final int halfSum = sum >>> 1;
        final boolean[][] tabulations = new boolean[nums.length][halfSum + 1];

        int i = 0;

        if (nums[i] > halfSum) {
            return false;
        }
        tabulations[i][nums[i]] = true;

        for (i = 1; i < nums.length; ++i) {
            final int num = nums[i];
            if (num > halfSum) {
                return false;
            }

            tabulations[i][num] = true;

            for (int subSum = 1; subSum <= halfSum; ++subSum) {
                tabulations[i][subSum] = tabulations[i - 1][subSum];
                if (tabulations[i][subSum]) {
                    continue;
                }

                final int otherSubSum = subSum - num;
                if (otherSubSum >= 0) {
                    tabulations[i][subSum] = tabulations[i - 1][otherSubSum];
                }
            }

            if (tabulations[i][halfSum]) {
                return true;
            }
        }

        return false;
    }
}
