class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int i = 0;
        int j = 0;
        int[] freq = new int[26];

        while (j < s2.length()) {
            freq[s2.charAt(j) - 'a']++;

            if (j - i + 1 == s1.length()) {

                for (int k = 0; k < s1.length(); k++) {
                    freq[s1.charAt(k) - 'a']--;
                }
                boolean isvalid = true;

                for (int k = 0; k < freq.length; k++) {
                    if (freq[k] > 0) {
                        isvalid = false;
                        break;
                    }
                }
                if (isvalid) {
                    return true;
                }

                for (int k = 0; k < s1.length(); k++) {
                    freq[s1.charAt(k) - 'a']++;
                }

                freq[s2.charAt(i) - 'a']--;
                i++;

            }
            j++;
        }
        return false;
    }
}