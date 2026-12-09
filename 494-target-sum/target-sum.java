class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int total = 0;
        for (int num : nums) {
            total += num;
        }

        if (target < -total || target > total) {
            return 0;
        }

        // +x ko -x karne se total 2*x kam hota hai.
        int drop = total - target;
        if (drop % 2 != 0) {
            return 0;
        }

        int subTarget = drop / 2;
        int n = nums.length;
        int[][] dp = new int[n + 1][subTarget + 1];
        dp[0][0] = 1;

        for (int i = 1; i <= n; i++) {
            int num = nums[i - 1];

            for (int s = 0; s <= subTarget; s++) {
                int skip = dp[i - 1][s];

                int pick = 0;
                if (num <= s) {
                    pick = dp[i - 1][s - num];
                }

                dp[i][s] = pick + skip;
            }
        }

        return dp[n][subTarget];
    }
}