class Solution {
    List<List<Integer>> result;

    public List<List<Integer>> subsets(int[] nums) {
        result = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        dfs(nums, list, 0);
        return result;
    }

    void dfs(int[] nums, List<Integer> list, int idx) {
        if (idx >= nums.length) {
            result.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[idx]);
        dfs(nums, list, idx + 1);
        list.remove(list.size() - 1);
        dfs(nums, list, idx + 1);
        return;
    }
}