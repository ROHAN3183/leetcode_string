
class Solution {
    Integer[][] dp;

    public int minDistance(String word1, String word2) {
        dp = new Integer[word1.length() + 1][word2.length() + 1];
        return dfs(word1, word2, 0, 0);
    }

    int dfs(String word1, String word2, int i, int j) {

        if (i == word1.length() && j == word2.length()) {
            return 0;
        }

        if (i >= word1.length() && j < word2.length()) {
            return word2.length() - j;
        }

        if (j >= word2.length() && i < word1.length()) {
            return word1.length() - i;
        }

        if (dp[i][j] != null) {
            return dp[i][j];
        }

        if (word1.charAt(i) == word2.charAt(j)) {
            return dp[i][j] = dfs(word1, word2, i + 1, j + 1);
        }

        int insertion = 1 + dfs(word1, word2, i, j + 1);
        int deletion = 1 + dfs(word1, word2, i + 1, j);
        int replacement = 1 + dfs(word1, word2, i + 1, j + 1);

        return dp[i][j] = Math.min(insertion,
                Math.min(deletion, replacement));
    }
}
