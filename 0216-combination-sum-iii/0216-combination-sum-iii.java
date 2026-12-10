class Solution {
    List<List<Integer>> result;

    public List<List<Integer>> combinationSum3(int k, int n) {
        List<Integer> list = new ArrayList<>();
        result = new ArrayList<>();
        dfs(1, k, n, list);
        return result;
    }

    void dfs(int idx, int k, int target, List<Integer> list) {
        if (k == 0 && target == 0) {
            result.add(new ArrayList<>(list));
            return;
        }
        if (idx > 9) {
            return;
        }

        for (int i = idx; i <= 9; i++) {

            if (target >= i) {
                list.add(i);
                dfs(i + 1, k - 1, target - i, list);
                list.remove(list.size() - 1);
            }
        }
        return;
    }
}