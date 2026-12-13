
class Solution {
    Integer[][][] dp;

    public int maxProfit(int k, int[] prices) {
        dp = new Integer[prices.length][2][k + 1];
        return dfs(prices, 0, 1, k);
    }

    int dfs(int[] prices, int idx, int buy, int cap) {

        if (idx >= prices.length || cap <= 0) {
            return 0;
        }

        if (dp[idx][buy][cap] != null) {
            return dp[idx][buy][cap];
        }

        int profit = 0;

        if (buy == 1) {
            int take = -prices[idx] + dfs(prices, idx + 1, 0, cap);
            int nottake = dfs(prices, idx + 1, 1, cap);

            profit = Math.max(take, nottake);

        } else {
            int take = prices[idx] + dfs(prices, idx + 1, 1, cap - 1);
            int nottake = dfs(prices, idx + 1, 0, cap);

            profit = Math.max(take, nottake);
        }

        return dp[idx][buy][cap] = profit;
    }
}
