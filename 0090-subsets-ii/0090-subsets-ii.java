class Solution {
    List<List<Integer>> result;

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<Integer> list = new ArrayList<>();
        result = new ArrayList<>();
        Arrays.sort(nums);
        dfs(nums, 0, list);
        return result;
    }

    void dfs(int[] nums, int idx, List<Integer> list) {

        result.add(new ArrayList<>(list));

        for (int i = idx; i < nums.length; i++) {

            if (i > idx && nums[i] == nums[i - 1]) {
                continue;
            }

            list.add(nums[i]);
            dfs(nums, i + 1, list);
            list.remove(list.size() - 1);
        }
        return;
    }
}