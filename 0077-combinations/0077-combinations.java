class Solution {
    List<List<Integer>> result;

    public List<List<Integer>> combine(int n, int k) {
        List<Integer> list = new ArrayList<>();
        result = new ArrayList<>();
        dfs(1, n, k, list);
        return result;
    }

    void dfs(int idx, int n, int k, List<Integer> list) {
        if (k == 0) {
            result.add(new ArrayList<>(list));
            return;
        }
        if (idx > n) {
            return;
        }

        for (int i = idx; i <= n; i++) {
            if (k > 0) {
                list.add(i);
                dfs(i + 1, n, k - 1, list);
                list.remove(list.size() - 1);
            }
        }
        return;
    }
}