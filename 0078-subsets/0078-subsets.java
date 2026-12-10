class Solution {
    List<List<Integer>> result;

    public List<List<Integer>> subsets(int[] nums) {
        result = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        dfs(nums, 0, list);
        return result;
    }

    void dfs(int[] nums, int idx, List<Integer> list) {
        if (idx >= nums.length) {
            result.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[idx]);
        dfs(nums, idx + 1, list);
        list.remove(list.size() - 1);

        dfs(nums, idx + 1, list);
        return;
    }
}