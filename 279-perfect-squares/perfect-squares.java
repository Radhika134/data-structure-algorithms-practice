class Solution {
    public int numSquares(int n) {
        int[] dp = new int[n + 1];

        for (int x = 1; x <= n; x++) {
            dp[x] = x; // x baar 1 use karke sum x bana sakti ho

            for (int j = 1; j * j <= x; j++) {
                int square = j * j;
                int candidate = 1 + dp[x - square];
                dp[x] = Math.min(dp[x], candidate);
            }
        }

        return dp[n];
    }
}