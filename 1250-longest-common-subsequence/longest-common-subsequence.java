class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char first = text1.charAt(i - 1);
                char second = text2.charAt(j - 1);

                if (first == second) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    int skipFirst = dp[i - 1][j];
                    int skipSecond = dp[i][j - 1];
                    dp[i][j] = Math.max(skipFirst, skipSecond);
                }
            }
        }

        return dp[m][n];
    }
}