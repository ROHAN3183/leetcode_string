class Solution {
    HashMap<String, Integer> map;

    public int findTargetSumWays(int[] nums, int target) {
        map = new HashMap<>();
        return dfs(nums, 0, target);
    }

    int dfs(int[] nums, int idx, int target) {
        if (idx >= nums.length) {
            if (target == 0) {
                return 1;
            }
            return 0;
        }
        String key = idx + "," + target;
        if (map.containsKey(key)) {
            return map.get(key);
        }
        int takePositive = dfs(nums, idx + 1, target - nums[idx] * 1);
        int takeNegative = dfs(nums, idx + 1, target - nums[idx] * -1);

        map.put(key, takePositive + takeNegative);

        return takePositive + takeNegative;
    }
}