class Solution {
    List<String> result;

    public List<String> generateParenthesis(int n) {
        StringBuilder str = new StringBuilder();
        result = new ArrayList<>();
        dfs(n, 0, 0, str);
        return result;
    }

    void dfs(int n, int open, int close, StringBuilder str) {
        if (open < close) {
            return;
        }
        if (open == n && close == n) {
            result.add(str.toString());
            return;
        }

        if (open < n) {
            str.append("(");
            dfs(n, open + 1, close, str);
            str.deleteCharAt(str.length() - 1);
        }

        if (open > close) {
            str.append(")");
            dfs(n, open, close + 1, str);
            str.deleteCharAt(str.length() - 1);
        }

        return;
    }
}