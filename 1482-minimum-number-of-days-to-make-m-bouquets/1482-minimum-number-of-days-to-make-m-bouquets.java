class Solution {
  public int minDays(int[] bloomDay, int m, int k) {
    int min = Integer.MAX_VALUE;
    int max = Integer.MIN_VALUE;
    int ans = -1;
    for (int i = 0; i < bloomDay.length; i++) {
      max = Math.max(max, bloomDay[i]);
      min = Math.min(min, bloomDay[i]);
    }
    int high = max;
    int low = min;
    while (low <= high) {
      int mid = low + (high - low) / 2;
      if (isvalid(bloomDay, mid, m, k)) {
        ans = mid;
        high = mid - 1;
      } else {
        low = mid + 1;
      }
    }
    return ans;
  }

  boolean isvalid(int[] bloomDay, int mid, int m, int k) {
    int count = 0;
    int ans = 0;
    for (int i = 0; i < bloomDay.length; i++) {
      if (bloomDay[i] <= mid) {
        count++;
      } else {
        count = 0;
      }
      if (count == k) {
        ans++;
        count = 0;
      }
    }
    return ans >= m;
  }
}