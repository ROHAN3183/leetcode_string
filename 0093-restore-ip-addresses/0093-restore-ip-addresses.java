class Solution {
    List<String> result;

    public List<String> restoreIpAddresses(String s) {
        result = new ArrayList<>();
        StringBuilder ans = new StringBuilder();
        dfs(s, 0, 0, ans);
        return result;
    }

    void dfs(String s, int idx, int k, StringBuilder ans) {
        if (k == 4) {
            if (idx == s.length()) {
                result.add(ans.substring(0, ans.length() - 1));
            }
            return;
        }
        for (int i = idx; i < Math.min(idx + 3, s.length()); i++) {

            String str = s.substring(idx, i + 1);
            int value = Integer.parseInt(str);

            if (str.length() > 1 && str.charAt(0) == '0') {
                break;
            }
            if (value >= 0 && value <= 255) {
                int oldLength = ans.length();
                ans.append(str).append(".");
                dfs(s, i + 1, k + 1, ans);
                ans.setLength(oldLength);
            }
        }
        return;
    }
}