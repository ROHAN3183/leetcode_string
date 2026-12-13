
class Solution {
    Integer[][] dp;

    public int change(int amount, int[] coins) {
        dp = new Integer[coins.length][amount + 1];
        return dfs(amount, coins, 0);
    }

    int dfs(int amount, int[] coins, int idx) {

        if (idx >= coins.length) {
            if (amount == 0) {
                return 1;
            }
            return 0;
        }

        if (dp[idx][amount] != null) {
            return dp[idx][amount];
        }

        int take = 0;

        if (amount >= coins[idx]) {
            take = dfs(amount - coins[idx], coins, idx);
        }

        int nottake = dfs(amount, coins, idx + 1);

        return dp[idx][amount] = take + nottake;
    }
}
