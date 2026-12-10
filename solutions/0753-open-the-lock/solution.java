// Start: 2026-12-10 15:00:07
// End: 2026-12-10 15:48:47

class Solution {
    private static final int MAX_VALUE = 10000;

    public int openLock(final String[] deadEnds, final String target) {
        final int targetNum = convert4DigitsToInt(target);
        final boolean deadNums[] = new boolean[MAX_VALUE];
        for (final String deadEnd : deadEnds) {
            final int deadNum = convert4DigitsToInt(deadEnd);
            deadNums[deadNum] = true;
        }
        
        if (deadNums[0]) {
            return -1;
        }

        final int[] minCounts = new int[MAX_VALUE];
        for (int i = MAX_VALUE - 1; i > 0; --i) {
            minCounts[i] = MAX_VALUE;
        }

        Queue<Integer> queue = new LinkedList<>();
        queue.add(0);

        while (!queue.isEmpty()) {
            final int cur = queue.poll();
            if (cur == targetNum) {
                break;
            }

            final int newCount = minCounts[cur] + 1;

            int next;
            next = increment(cur, 1);
            if (!deadNums[next] && minCounts[next] > newCount) {
                minCounts[next] = newCount;
                queue.add(next);
            }

            next = increment(cur, 10);
            if (!deadNums[next] && minCounts[next] > newCount) {
                minCounts[next] = newCount;
                queue.add(next);
            }

            next = increment(cur, 100);
            if (!deadNums[next] && minCounts[next] > newCount) {
                minCounts[next] = newCount;
                queue.add(next);
            }

            next = increment(cur, 1000);
            if (!deadNums[next] && minCounts[next] > newCount) {
                minCounts[next] = newCount;
                queue.add(next);
            }

            next = decrement(cur, 1);
            if (!deadNums[next] && minCounts[next] > newCount) {
                minCounts[next] = newCount;
                queue.add(next);
            }

            next = decrement(cur, 10);
            if (!deadNums[next] && minCounts[next] > newCount) {
                minCounts[next] = newCount;
                queue.add(next);
            }

            next = decrement(cur, 100);
            if (!deadNums[next] && minCounts[next] > newCount) {
                minCounts[next] = newCount;
                queue.add(next);
            }

            next = decrement(cur, 1000);
            if (!deadNums[next] && minCounts[next] > newCount) {
                minCounts[next] = newCount;
                queue.add(next);
            }
        }

        return minCounts[targetNum] != MAX_VALUE ? minCounts[targetNum] : -1;
    }

    public static int convert4DigitsToInt(final String digit4) {
        return (digit4.charAt(0) - '0') * 1000
            + (digit4.charAt(1) - '0') * 100
            + (digit4.charAt(2) - '0') * 10
            + digit4.charAt(3) - '0';
    }

    public static int increment(final int current, final int digit) {
        final int curDigit = current / digit % 10;
        final int newDigit = (curDigit + 1) % 10;
        return current + (newDigit - curDigit) * digit;
    }

    public static int decrement(final int current, final int digit) {
        final int curDigit = current / digit % 10;
        final int newDigit = (curDigit + 9) % 10;
        return current + (newDigit - curDigit) * digit;
    }
}
