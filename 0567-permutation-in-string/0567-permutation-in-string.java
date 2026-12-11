class Solution {
  public boolean checkInclusion(String p, String s) {
    int[] freq = new int[26];

    for (int i = 0; i < p.length(); i++) {
      freq[p.charAt(i) - 'a']++;
    }
    int i = 0;
    int j = 0;
    int k = p.length();
    while (j < s.length()) {
      freq[s.charAt(j) - 'a']--;
      if (j - i + 1 == k) {
        boolean isvalid = true;
        for (int x = 0; x < 26; x++) {
          if (freq[x] != 0) {
            isvalid = false;
            break;
          }
        }
        if (isvalid) {
          return true;
        }
        freq[s.charAt(i) - 'a']++;
        i++;
      }
      j++;
    }
    return false;
  }
}