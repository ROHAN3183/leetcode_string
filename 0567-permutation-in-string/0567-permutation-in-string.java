class Solution {
  public boolean checkInclusion(String s1, String s2) {
    int[] freq = new int[26];

    for (int i = 0; i < s1.length(); i++) {
      freq[s1.charAt(i) - 'a']++;
    }

    int i = 0;
    int j = 0;

    while (j < s2.length()) {

      if (j - i + 1 == s1.length()) {

        for (int k = i; k <= j; k++) {
          freq[s2.charAt(k) - 'a']--;
        }

        boolean valid = true;

        for (int k = 0; k < 26; k++) {

          if (freq[k] != 0) {
            valid = false;
            break;
          }
        }
        for (int k = 0; k < 26; k++) {
          freq[k] = 0;
        }
        for (int k = 0; k < s1.length(); k++) {
          freq[s1.charAt(k) - 'a']++;
        }

        if (valid) {
          return true;
        }

        i++;
      }
      j++;
    }
    return false;
  }
}