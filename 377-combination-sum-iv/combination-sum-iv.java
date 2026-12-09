class Solution {
    public int combinationSum4(int[] nums, int target) {
        int[] ways = new int[target + 1];
        ways[0] = 1;

        for (int s = 1; s <= target; s++) {
            for (int num : nums) {
                if (num <= s) {
                    ways[s] += ways[s - num];
                }
            }
        }
        return ways[target];
    }
}