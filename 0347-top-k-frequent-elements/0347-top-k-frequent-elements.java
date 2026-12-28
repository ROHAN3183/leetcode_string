class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            int key = entry.getKey();
            int val = entry.getValue();

            pq.offer(new int[] { key, val });

            while (pq.size() > k) {
                pq.poll();
            }

        }
        int[] ans = new int[k];
        int idx = 0;
        while (!pq.isEmpty()) {
            int[] node = pq.poll();
            ans[idx++] = node[0];

        }
        return ans;
    }
}