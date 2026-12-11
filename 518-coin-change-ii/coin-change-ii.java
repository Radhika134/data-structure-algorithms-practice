class Solution {
    public int change(int amount, int[] coins) {
        int[] ways = new int[amount + 1];
        ways[0] = 1;

        for (int coin : coins) {
            for (int s = coin; s <= amount; s++) {
                ways[s] += ways[s - coin];
            }
        }

        return ways[amount];
    }
}