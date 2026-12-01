class Solution {
    HashSet<String> set;

    public List<String> removeInvalidParentheses(String s) {
        set = new HashSet<>();
        List<String> list = new ArrayList<>();
        StringBuilder str = new StringBuilder();
        int maxSize = 0;
        dfs(s, 0, str, 0);
        for (String i : set) {
            maxSize = Math.max(maxSize, i.length());
        }
        for (String i : set) {
            if (i.length() == maxSize) {
                list.add(i);
            }
        }
        return list;
    }

    void dfs(String s, int idx, StringBuilder str, int count) {
        if (count < 0) {
            return;
        }
        if (idx == s.length()) {
            if (count == 0) {
                set.add(str.toString());
            }
            return;
        }
        if (Character.isLetter(s.charAt(idx))) {
            str.append(s.charAt(idx));
            dfs(s, idx + 1, str, count);
            str.deleteCharAt(str.length() - 1);
        } else {

            if (s.charAt(idx) == '(') {
                str.append(s.charAt(idx));
                dfs(s, idx + 1, str, count + 1);
                str.deleteCharAt(str.length() - 1);
            }
            if (s.charAt(idx) == ')') {
                str.append(s.charAt(idx));
                dfs(s, idx + 1, str, count - 1);
                str.deleteCharAt(str.length() - 1);
            }
            dfs(s, idx + 1, str, count);
        }
        return;
    }
}