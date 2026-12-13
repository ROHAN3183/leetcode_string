class Solution {
  public int[] maxSlidingWindow(int[] nums, int k) {
    Deque<int[]> deque = new LinkedList<>();
    int[] result = new int[nums.length - k + 1];
    int i = 0;
    int j = 0;
    int idx = 0;
    while (j < nums.length) {
      while (!deque.isEmpty() && deque.peekLast()[1] < nums[j]) {
        deque.pollLast();
      }
      deque.addLast(new int[] { j, nums[j] });
      while (j - i + 1 == k) {
        while (!deque.isEmpty() && deque.peek()[0] < i) {
          deque.pollFirst();
        }
        result[idx++] = deque.peekFirst()[1];
        i++;
      }
      j++;
    }
    return result;
  }
}