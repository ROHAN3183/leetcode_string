
class Solution {
    Integer[][] dp;

    public int maxProfit(int[] prices) {
        dp = new Integer[prices.length][2];
        return dfs(prices, 1, 0);
    }

    int dfs(int[] prices, int buy, int idx) {

        if (idx >= prices.length) {
            return 0;
        }

        if (dp[idx][buy] != null) {
            return dp[idx][buy];
        }

        int profit = 0;

        if (buy == 1) {
            int take = -prices[idx] + dfs(prices, 0, idx + 1);
            int nottake = dfs(prices, 1, idx + 1);

            profit = Math.max(take, nottake);

        } else {
            int take = prices[idx] + dfs(prices, 1, idx + 2);
            int nottake = dfs(prices, 0, idx + 1);

            profit = Math.max(take, nottake);
        }

        return dp[idx][buy] = profit;
    }
}
