class Solution {
  public List<List<Integer>> threeSum(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();

    Arrays.sort(nums);

    for (int i = 0; i < nums.length - 1; i++) {

      if (i > 0 && nums[i - 1] == nums[i]) {
        continue;
      }

      int target = -nums[i];
      int low = i + 1;
      int high = nums.length - 1;

      while (low < high) {

        if (nums[low] + nums[high] == target) {

          List<Integer> list = new ArrayList<>();

          list.add(nums[low]);
          list.add(nums[high]);
          list.add(nums[i]);

          result.add(new ArrayList<>(list));
          while (low < high && nums[low] == nums[low + 1]) {
            low++;
          }
          while (low < high && nums[high] == nums[high - 1]) {
            high--;
          }

          low++;
          high--;

        } else if (nums[low] + nums[high] > target) {
          high--;
        } else {
          low++;
        }
      }
    }
    return result;
  }
}