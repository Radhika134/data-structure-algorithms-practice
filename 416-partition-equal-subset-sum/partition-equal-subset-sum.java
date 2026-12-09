class Solution {
    public boolean canPartition(int[] nums) {
        int total = 0;
        for (int num : nums) {
            total += num;
        }

        if (total % 2 != 0) {
            return false;
        }

        int target = total / 2;
        int n = nums.length;
        boolean[][] dp = new boolean[n + 1][target + 1];
        dp[0][0] = true;

        for (int i = 1; i <= n; i++) {
            int num = nums[i - 1];

            for (int s = 0; s <= target; s++) {
                boolean skip = dp[i - 1][s];

                boolean pick = false;
                if (num <= s) {
                    pick = dp[i - 1][s - num];
                }

                dp[i][s] = pick || skip;
            }
        }

        return dp[n][target];
    }
}