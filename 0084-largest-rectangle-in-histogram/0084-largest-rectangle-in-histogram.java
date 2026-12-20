class Solution {
  public int largestRectangleArea(int[] heights) {
    int max = 0;
    int[] left = prevSmaller(heights);
    int[] right = nextSmaller(heights);
    for (int i = 0; i < heights.length; i++) {
      int area = heights[i] * (right[i] - left[i] - 1);
      max = Math.max(max, area);
    }
    return max;
  }

  int[] nextSmaller(int[] heights) {
    Stack<Integer> stack = new Stack<>();
    int[] ans = new int[heights.length];

    for (int i = heights.length - 1; i >= 0; i--) {
      while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
        stack.pop();
      }

      if (stack.size() > 0) {
        ans[i] = stack.peek();
      } else {
        ans[i] = heights.length;
      }
      stack.push(i);
    }
    return ans;
  }

  int[] prevSmaller(int[] heights) {
    Stack<Integer> stack = new Stack<>();
    int[] ans = new int[heights.length];
    for (int i = 0; i < heights.length; i++) {
      while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
        stack.pop();
      }
      if (stack.size() > 0) {
        ans[i] = stack.peek();
      } else {
        ans[i] = -1;
      }
      stack.push(i);
    }
    return ans;
  }
}