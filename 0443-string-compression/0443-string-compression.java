class Solution {
  public int compress(char[] chars) {
    int idx = 0;
    int i = 0;
    int j = 0;

    for (int k = 0; k < chars.length; k++) {
      while (j < chars.length && chars[i] == chars[j]) {
        j++;
      }

      if (j - i > 1) {
        chars[idx++] = chars[i];
        int count = j - i;
        String ans = Integer.toString(count);
        for (char c : ans.toCharArray()) {
          chars[idx++] = c;
        }
      } else if (j - i == 1) {
        chars[idx++] = chars[i];
      }
      i = j;

    }
    return idx;

  }
}