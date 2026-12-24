class Solution {
  public int shipWithinDays(int[] weights, int days) {

    int min = Integer.MIN_VALUE;
    int sum = 0;

    for (int i = 0; i < weights.length; i++) {
      sum += weights[i];
      min = Math.max(min, weights[i]);
    }

    int low = min;
    int high = sum;
    int ans = 0;
    while (low <= high) {
      int mid = low + (high - low) / 2;
      if (isvalid(weights, mid, days)) {
        ans = mid;
        high = mid - 1;
      } else {
        low = mid + 1;
      }
    }
    return ans;
  }

  boolean isvalid(int[] weights, int mid, int days) {
    int w = 0;
    int d = 1;
    for (int i = 0; i < weights.length; i++) {
      if (w + weights[i] <= mid) {
        w = w + weights[i];
      } else {
        w = weights[i];
        d++;
      }
    }
    return d <= days;
  }
}