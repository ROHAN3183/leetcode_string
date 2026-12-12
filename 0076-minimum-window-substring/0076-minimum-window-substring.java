class Solution {
  public String minWindow(String s, String t) {
    HashMap<Character, Integer> map = new HashMap<>();

    for (int i = 0; i < t.length(); i++) {
      char ch = t.charAt(i);
      map.put(ch, map.getOrDefault(ch, 0) + 1);
    }

    int i = 0;
    int j = 0;
    int count = 0;
    int k = t.length();
    int min = Integer.MAX_VALUE;
    int startIdx = -1;

    while (j < s.length()) {
      if (map.containsKey(s.charAt(j))) {
        if (map.get(s.charAt(j)) > 0) {
          count++;
        }
        map.put(s.charAt(j), map.getOrDefault(s.charAt(j), 0) - 1);
      }
      while (count == k) {
        if (j - i + 1 < min) {
          startIdx = i;
          min = j - i + 1;
        }
        if (map.containsKey(s.charAt(i))) {
          map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
          if (map.get(s.charAt(i)) > 0) {
            count--;
          }
        }
        i++;
      }
      j++;
    }
    return min == Integer.MAX_VALUE ? "" : s.substring(startIdx, startIdx + min);

  }
}