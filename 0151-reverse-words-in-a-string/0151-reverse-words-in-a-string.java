class Solution {
  public String reverseWords(String s) {
    String[] str = s.trim().split("\\s+");
    StringBuilder ans = new StringBuilder();

    reverse(str);

    for (int i = 0; i < str.length; i++) {
      ans.append(str[i]).append(" ");
    }

    return ans.substring(0, ans.length() - 1);
  }

  void reverse(String[] str) {
    int i = 0;
    int j = str.length - 1;

    while (i < j) {
      String temp = str[i];
      str[i] = str[j];
      str[j] = temp;
      i++;
      j--;
    }
  }
}