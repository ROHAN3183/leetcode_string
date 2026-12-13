
class Solution {
    Integer[][] dp;

    public int coinChange(int[] coins, int amount) {
        dp = new Integer[coins.length][amount + 1];

        int ans = dfs(amount, coins, 0);

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

    int dfs(int amount, int[] coins, int idx) {

        if (idx >= coins.length) {
            if (amount == 0) {
                return 0;
            }
            return Integer.MAX_VALUE;
        }

        if (dp[idx][amount] != null) {
            return dp[idx][amount];
        }

        int take = Integer.MAX_VALUE;

        if (amount >= coins[idx]) {
            int result = dfs(amount - coins[idx], coins, idx);

            if (result != Integer.MAX_VALUE) {
                take = 1 + result;
            }
        }

        int nottake = dfs(amount, coins, idx + 1);

        return dp[idx][amount] = Math.min(take, nottake);
    }
}
