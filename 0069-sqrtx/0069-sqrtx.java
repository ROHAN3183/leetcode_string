class Solution {
  public int mySqrt(int target) {
    int low = 1;
    int high = target;
    int ans = 0;
    while (low <= high) {
      int mid = low + (high - low) / 2;

      if ((long) mid * mid == target) {
        return mid;
      } else if ((long) mid * mid < target) {
        ans = mid;
        low = mid + 1;
      } else {
        high = mid - 1;
      }
    }
    return ans;
  }
}