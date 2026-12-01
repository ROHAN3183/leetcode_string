class Solution {
    HashMap<String, Integer> map;
    Boolean[] dp;

    public boolean wordBreak(String s, List<String> wordDict) {
        dp = new Boolean[s.length()];
        map = new HashMap<>();
        for (int i = 0; i < wordDict.size(); i++) {
            map.put(wordDict.get(i), i);
        }
        return dfs(s, 0);
    }

    boolean dfs(String s, int idx) {
        if (idx >= s.length()) {
            return true;
        }

        if (dp[idx] != null) {
            return dp[idx];
        }

        for (int i = idx; i < s.length(); i++) {
            String str = s.substring(idx, i + 1);
            if (map.containsKey(str)) {
                if (dfs(s, i + 1)) {
                    return dp[idx] = true;
                }
            }
        }
        return dp[idx] = false;
    }
}
