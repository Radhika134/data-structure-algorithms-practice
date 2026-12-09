class Solution {
    public int lastStoneWeightII(int[] stones) {
        int total = 0;
        for (int stone : stones) {
            total += stone;
        }

        int n = stones.length;
        int half = total / 2;
        boolean[][] dp = new boolean[n + 1][half + 1];
        dp[0][0] = true;

        for (int i = 1; i <= n; i++) {
            int stone = stones[i - 1];

            for (int s = 0; s <= half; s++) {
                boolean skip = dp[i - 1][s];

                boolean pick = false;
                if (stone <= s) {
                    pick = dp[i - 1][s - stone];
                }

                dp[i][s] = pick || skip;
            }
        }

        int s = half;
        while (!dp[n][s]) {
            s--;
        }

        return total - 2 * s;
    }
}