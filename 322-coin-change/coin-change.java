class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int impossible = amount + 1;
        int[][] dp = new int[n + 1][amount + 1];

        for (int s = 1; s <= amount; s++) {
            dp[0][s] = impossible;
        }

        for (int i = 1; i <= n; i++) {
            int coin = coins[i - 1];

            for (int s = 1; s <= amount; s++) {
                int skip = dp[i - 1][s];

                int pick = impossible;
                if (coin <= s && dp[i][s - coin] != impossible) {
                    pick = 1 + dp[i][s - coin];
                }

                dp[i][s] = Math.min(pick, skip);
            }
        }

        return dp[n][amount] == impossible ? -1 : dp[n][amount];
    }
}