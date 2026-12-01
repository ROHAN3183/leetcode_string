class Solution {
    Integer[][] dp;
    int total = 0;

    public int findTargetSumWays(int[] nums, int target) {

        for (int x : nums) {
            total += x;
        }
        dp = new Integer[nums.length + 1][2 * total + 1];
        return dfs(nums, 0, target, 0);
    }

    int dfs(int[] nums, int idx, int target, int sum) {
        if (idx == nums.length) {
            if (sum == target) {
                return 1;
            }
            return 0;
        }
        if (dp[idx][total + sum] != null) {
            return dp[idx][total + sum];
        }
        int takepositive = dfs(nums, idx + 1, target, sum + nums[idx] * 1);
        int takenegative = dfs(nums, idx + 1, target, sum + nums[idx] * -1);

        return dp[idx][total + sum] = takepositive + takenegative;

    }
}