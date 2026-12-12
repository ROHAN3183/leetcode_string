class Solution {
  HashMap<Integer, Integer> map = new HashMap<>();
  Boolean[][] dp;

  public boolean canCross(int[] stones) {

    if (stones[1] != 1) {
      return false;
    }

    map.clear();

    for (int i = 0; i < stones.length; i++) {
      map.put(stones[i], i);
    }

    dp = new Boolean[stones.length + 1][stones.length + 1];

    return dfs(stones, 0, 0);
  }

  boolean dfs(int[] nums, int idx, int prev) {

    if (idx == nums.length - 1) {
      return true;
    }

    if (dp[idx][prev] != null) {
      return dp[idx][prev];
    }

    for (int i = -1; i <= 1; i++) {

      int nextStep = prev + i;

      if (nextStep <= 0) {
        continue;
      }

      if (map.containsKey(nums[idx] + nextStep)) {

        int nextIdx = map.get(nums[idx] + nextStep);

        if (dfs(nums, nextIdx, nextStep)) {
          return dp[idx][prev] = true;
        }
      }
    }

    return dp[idx][prev] = false;
  }
}