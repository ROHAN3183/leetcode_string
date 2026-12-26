class Solution {
    public String longestPalindrome(String s) {
        int max = 0;
        int start = -1;
        for (int i = 0; i < s.length(); i++) {

            int len1 = isvalid(s, i, i);
            int len2 = isvalid(s, i, i + 1);

            int len = Math.max(len1, len2);
            
            if (max < len) {
                start = i - (len - 1) / 2;
                max = len;
            }

        }
        return s.substring(start, start + max);
    }

    int isvalid(String str, int idx1, int idx2) {
        int i = idx1;
        int j = idx2;

        while (i >= 0 && j < str.length() && str.charAt(i) == str.charAt(j)) {
            i--;
            j++;
        }
        return j - i - 1;
    }
}