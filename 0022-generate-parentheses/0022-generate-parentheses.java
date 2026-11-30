class Solution {
    List<String> result;

    public List<String> generateParenthesis(int n) {
        result = new ArrayList<>();
        StringBuilder str = new StringBuilder();
        dfs(n, str, n, n);
        return result;
    }

    void dfs(int n, StringBuilder str, int open, int close) {
        if (str.length() == 2 * n) {
            result.add(str.toString());
            return;
        }
        if (open > 0) {
            str.append("(");
            dfs(n, str, open - 1, close);
            str.deleteCharAt(str.length() - 1);
        }
        if (open < close) {
            str.append(")");
            dfs(n, str, open, close - 1);
            str.deleteCharAt(str.length() - 1);
        }
        return;
    }
}