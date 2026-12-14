class Solution {

    Integer[][] dp;

    public int longestCommonSubsequence(String text1, String text2) {
        dp = new Integer[text1.length()][text2.length()];
        return dfs(text1, text2, 0, 0);
    }

    int dfs(String s1, String s2, int i, int j) {

        if (i == s1.length() || j == s2.length()) {
            return 0;
        }

        if (dp[i][j] != null) {
            return dp[i][j];
        }

        int op1 = 0;
        if (s1.charAt(i) == s2.charAt(j)) {
            op1 = 1 + dfs(s1, s2, i + 1, j + 1);
        }

        int op2 = dfs(s1, s2, i + 1, j);

        int op3 = dfs(s1, s2, i, j + 1);

        return dp[i][j] = Math.max(op1, Math.max(op2, op3));
    }
}