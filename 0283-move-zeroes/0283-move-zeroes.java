class Solution {
  public void moveZeroes(int[] nums) {
    int j = -1;
    for (int i = 0; i < nums.length; i++) {
      if (nums[i] != 0) {
        j++;
        nums[j] = nums[i];
      }
    }
    if (j != -1) {
      j++;
      while (j < nums.length) {
        nums[j] = 0;
        j++;
      }
    }
    return;
  }
}