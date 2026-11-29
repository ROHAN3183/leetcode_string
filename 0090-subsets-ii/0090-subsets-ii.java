class Solution {
    List<List<Integer>> result;

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        result = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        Arrays.sort(nums);
        dfs(nums, 0, list);
        return result;
    }

    void dfs(int[] arr, int idx, List<Integer> list) {
        result.add(new ArrayList<>(list));
        for (int i = idx; i < arr.length; i++) {
            if (i > idx && arr[i - 1] == arr[i]) {
                continue;
            }
            list.add(arr[i]);
            dfs(arr, i + 1, list);
            list.remove(list.size() - 1);

        }
        return;
    }
}