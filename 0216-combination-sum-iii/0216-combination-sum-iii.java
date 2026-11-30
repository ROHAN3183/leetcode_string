class Solution {
    List<List<Integer>> result;

    public List<List<Integer>> combinationSum3(int k, int n) {
        int[] arr = new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        result = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        dfs(arr, k, n, 0, list);
        return result;
    }

    void dfs(int[] arr, int k, int sum, int idx, List<Integer> list) {

        if (sum == 0 && k == 0) {
            result.add(new ArrayList<>(list));
            return;
        }
        if (idx >= arr.length || k <= 0 || sum <= 0) {
            return;
        }

        if (sum - arr[idx] >= 0) {
            list.add(arr[idx]);
            dfs(arr, k - 1, sum - arr[idx], idx + 1, list);
            list.remove(list.size() - 1);
        }
        dfs(arr, k, sum, idx + 1, list);
        return;
    }
}
