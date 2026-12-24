class Solution {
  public int minEatingSpeed(int[] piles, int h) {
    int low = 1;
    int max = 0;
    int ans = 0;
    for (int i = 0; i < piles.length; i++) {
      max = Math.max(max, piles[i]);
    }
    int high = max;
    while (low <= high) {
      int mid = low + (high - low) / 2;
      if (isvalid(piles, mid, h)) {
        ans = mid;
        high = mid - 1;
      } else {
        low = mid + 1;
      }
    }
    return ans;
  }

  boolean isvalid(int[] piles, int speed, int h) {
    int sum = 0;
    for (int i = 0; i < piles.length; i++) {

      sum += Math.ceil((double) piles[i] / speed);
      if (sum > h) {
        return false;
      }
    }
    return sum <= h;
  }
}