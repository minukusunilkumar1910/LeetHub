class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int size = 1 << n;

        int[] prereq = new int[n];

        // Store prerequisites for each node
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prereq[v] |= (1 << u);
        }

        long[] dp = new long[size];

        Arrays.fill(dp, Long.MIN_VALUE);
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {

            if (dp[mask] == Long.MIN_VALUE) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                // Skip already processed nodes
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                // Check whether all prerequisites are completed
                if ((prereq[i] & mask) == prereq[i]) {

                    int newMask = mask | (1 << i);

                    long profit = dp[mask] + (long) score[i] * position;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return (int) dp[size - 1];
    }
}