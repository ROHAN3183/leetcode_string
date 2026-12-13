class Solution {
    int[][] dp;

    public int longestStrChain(String[] words) {
        Arrays.sort(words, (a, b) -> a.length() - b.length());

        dp = new int[words.length][words.length + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return dfs(words, 0, -1);
    }

    int dfs(String[] words, int idx, int prev) {
        if (idx >= words.length) {
            return 0;
        }

        if (dp[idx][prev + 1] != -1) {
            return dp[idx][prev + 1];
        }

        int take = 0;

        if (prev == -1) {
            take = 1 + dfs(words, idx + 1, idx);
        } else if (isValid(words[prev], words[idx])) {
            take = 1 + dfs(words, idx + 1, idx);
        }

        int nottake = dfs(words, idx + 1, prev);

        return dp[idx][prev + 1] = Math.max(take, nottake);
    }

    boolean isValid(String str1, String str2) {
        int i = 0;
        int j = 0;

        if (str2.length() - str1.length() > 1 ||
            str2.length() == str1.length()) {
            return false;
        }

        int count = 0;

        while (i < str1.length() && j < str2.length()) {
            if (str1.charAt(i) != str2.charAt(j)) {
                count++;
                j++;
            } else {
                i++;
                j++;
            }

            if (count > 1) {
                return false;
            }
        }

        return true;
    }
}