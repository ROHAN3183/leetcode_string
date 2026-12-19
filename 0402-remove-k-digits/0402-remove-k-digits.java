class Solution {
  public String removeKdigits(String num, int k) {
    if (num.length() == k) {
      return "0";
    }
    Stack<Integer> stack = new Stack<>();
    for (int i = 0; i < num.length(); i++) {
      if (stack.isEmpty()) {

      } else {
        while (!stack.isEmpty() && k > 0 && stack.peek() > num.charAt(i) - '0') {
          stack.pop();
          k--;
        }
      }
      stack.push(num.charAt(i) - '0');
    }
    while (!stack.isEmpty() && k > 0) {
      stack.pop();
      k--;
    }
    StringBuilder str = new StringBuilder();

    while (!stack.isEmpty()) {
      str.append(stack.pop());
    }
    str.reverse();
    while (str.length() > 0 && str.charAt(0) == '0') {
      str.deleteCharAt(0);
    }
    return str.toString().length() == 0 ? "0" : str.toString();
  }
}