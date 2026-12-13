
class Solution {
    Integer[][] dp;

    public int maxProfit(int[] prices, int fee) {
        dp = new Integer[prices.length][2];
        return dfs(prices, 0, 1, fee);
    }

    int dfs(int[] prices, int idx, int buy, int fee) {

        if (idx >= prices.length) {
            return 0;
        }

        if (dp[idx][buy] != null) {
            return dp[idx][buy];
        }

        int profit = 0;

        if (buy == 1) {
            int take = -prices[idx] + dfs(prices, idx + 1, 0, fee);
            int nottake = dfs(prices, idx + 1, 1, fee);

            profit = Math.max(take, nottake);

        } else {
            int take = prices[idx] - fee + dfs(prices, idx + 1, 1, fee);
            int nottake = dfs(prices, idx + 1, 0, fee);

            profit = Math.max(take, nottake);
        }

        return dp[idx][buy] = profit;
    }
}

