// Start: 2026-12-09 15:05:08
// End: 2026-12-09 16:14:56

// coins[i] > amount 인 동전들은 모두 필터링
// 타뷸레이션을 사용하여 O(N * amount) 시간복잡도로 해결

class Solution {
    public int coinChange(final int[] coins, final int amount) {
        if (amount == 0) {
            return 0;
        }

        final int[] counts = new int[amount + 1];
        for (int i = counts.length - 1; i > 0; --i) {
            counts[i] = Integer.MAX_VALUE;
        }

        ArrayList<Integer> usableCoins = new ArrayList<>(coins.length);
        for (int i = coins.length - 1; i >= 0; --i) {
            final int coinValue = coins[i];
            if (coinValue <= amount) {
                counts[coinValue] = 1;
                usableCoins.add(coinValue);
            }
        }
        if (usableCoins.isEmpty()) {
            return -1;
        }

        final int numOfCoin = usableCoins.size();

        for (int sum = 1; sum < amount; ++sum) {
            if (counts[sum] == Integer.MAX_VALUE) {
                continue;
            }

            for (int i = 0; i < numOfCoin; ++i) {
                final int coin = usableCoins.get(i);
                final int next = sum + coin;
                if (next > amount) {
                    continue;
                }
                counts[next] = Integer.min(counts[next], counts[sum] + 1);
            }
        }

        return counts[amount] != Integer.MAX_VALUE ? counts[amount] : -1;
    }
}
