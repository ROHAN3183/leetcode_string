class Solution {
    public String longestPalindrome(String s) {
        int max = 0;
        int idx = -1;
        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length(); j++) {
                if (isvalid(s.substring(i, j + 1)) && max < j - i + 1) {
                    max = j - i + 1;
                    idx = i;
                }
            }
        }
        return s.substring(idx, idx + max);
    }

    boolean isvalid(String str) {
        int i = 0;
        int j = str.length() - 1;

        while (i < j) {
            if (str.charAt(i) != str.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}