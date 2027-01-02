class Solution {
    public int compress(char[] chars) {

        int i = 0;
        int j = 0;
        int idx = 0;

        while (j < chars.length) {

            while (j < chars.length && chars[i] == chars[j]) {
                j++;
            }

            int size = j - i;
            String ans = Integer.toString(size);
            chars[idx] = chars[i];
            idx++;

            if (size > 1) {
                for (int k = 0; k < ans.length(); k++) {
                    chars[idx] = ans.charAt(k);
                    idx++;
                }
            }
            i = j;
            

        }
        return idx;
    }
}