class Solution {
  public int singleNumber(int[] nums) {
    HashMap<Integer, Integer> map = new HashMap<>();
    
    for (int i = 0; i < nums.length; i++) {
      map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
    }

    for (Map.Entry<Integer, Integer> entrySet : map.entrySet()) {
      int freq = entrySet.getValue();
      int key = entrySet.getKey();
      if (freq == 1) {
        return key;
      }
    }
    return -1;
  }
}