class Solution {
  public int smallestDivisor(int[] nums, int threshold) {
    int result = 1;
    int low = 1;
    int high = 0;

    for (int num : nums) {
      high = Math.max(num, high);
    }

    while (low <= high) {
      int mid = low + (high - low) / 2;
      long ans = 0;

      for (int num : nums) {
        ans += (long) Math.ceil((double) num / mid);
      }

      if (ans > threshold) {
        low = mid + 1;
      } else {
        result = mid;
        high = mid - 1;
      }
    }

    return result;
  }
}