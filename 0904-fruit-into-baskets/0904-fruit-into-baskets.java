class Solution {
    public int totalFruit(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int i = 0;
        int j = 0;
        int max = 0;
        while (j < nums.length) {

            map.put(nums[j], map.getOrDefault(nums[j], 0) + 1);

            while (map.size() > 2) {
                int key = nums[i];
                if (map.containsKey(key)) {
                    int freq = map.get(key);
                    if (freq == 1) {
                        map.remove(key);
                    } else {
                        map.put(key, freq - 1);
                    }
                }
                i++;
            }

            max = Math.max(max, j - i + 1);

            j++;

        }
        return max;
    }
}