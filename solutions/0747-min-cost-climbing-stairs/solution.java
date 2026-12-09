// Start: 2026-12-09 14:07:29
// End: 2026-12-09 14:59:44

// minCosts[i]: i번째 계단위에 있는 상태에서, 현재까지 사용한 최소 cost 합
// 도착지　정상까지 올라가야 하므로, 계단을 한 칸 더 만들어야 함

class Solution {
    public int minCostClimbingStairs(final int[] cost) {
        final int[] minCosts = new int[cost.length + 1];

        // minCosts[0] = 0;
        // minCosts[1] = 0;
        for (int i = 2; i < minCosts.length; ++i) {
            minCosts[i] = Integer.min(
                minCosts[i - 2] + cost[i - 2],
                minCosts[i - 1] + cost[i - 1]
            );
        }

        return minCosts[minCosts.length - 1];
    }
}
