class Solution {
    List<List<Integer>> result;

    public List<List<Integer>> permuteUnique(int[] nums) {
        boolean[] visited = new boolean[nums.length];
        List<Integer> list = new ArrayList<>();
        result = new ArrayList<>();
        Arrays.sort(nums);
        dfs(nums, visited, list);
        return result;
    }

    void dfs(int[] nums, boolean[] visited, List<Integer> list) {
        if (list.size() == nums.length) {
            result.add(new ArrayList<>(list));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1] && visited[i - 1]) {
                continue;
            }
            if (!visited[i]) {
                visited[i] = true;
                list.add(nums[i]);
                dfs(nums, visited, list);
                visited[i] = false;
                list.remove(list.size() - 1);

            }
        }
        return;
    }
}