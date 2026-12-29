class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) pre[e[1]] |= 1 << e[0];
        int full = 1 << n;
        int[] dp = new int[full];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 0; mask < full; mask++) {
            if (dp[mask] < 0) continue;
            int pos = Integer.bitCount(mask) + 1;
            for (int i = 0; i < n; i++) {
                if ((mask >> i & 1) == 0 && (pre[i] & mask) == pre[i]) {
                    int next = mask | 1 << i;
                    dp[next] = Math.max(dp[next], dp[mask] + score[i] * pos);
                }
            }
        }
        return dp[full - 1];
    }
}