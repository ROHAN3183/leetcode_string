class Solution {
  public int splitArray(int[] nums, int k) {
    int low = 0;
    int sum = 0;

    for (int i = 0; i < nums.length; i++) {
      sum += nums[i];
      low = Math.max(low, nums[i]);
    }

    int high = sum;
    int ans = 0;
    while (low <= high) {
      int mid = low + (high - low) / 2;
      if (isvalid(nums, mid, k)) {
        ans = mid;
        high = mid - 1;
      } else {
        low = mid + 1;
      }
    }
    return ans;
  }

  boolean isvalid(int[] nums, int mid, int k) {
    int count = 1;
    int sum = 0;
    for (int i = 0; i < nums.length; i++) {
      if (sum + nums[i] <= mid) {
        sum += nums[i];
      } else {
        sum = nums[i];
        count++;
      }
    }
    return count <= k;
  }
}