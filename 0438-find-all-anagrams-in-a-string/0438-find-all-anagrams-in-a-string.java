class Solution {
  public List<Integer> findAnagrams(String s, String p) {
    int[] freq = new int[26];
    List<Integer> list = new ArrayList<>();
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
          list.add(i);
        }
        freq[s.charAt(i) - 'a']++;
        i++;
      }
      j++;
    }
    return list;
  }
}