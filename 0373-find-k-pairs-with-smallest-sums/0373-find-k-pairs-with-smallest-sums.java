class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
        List<List<Integer>> result = new ArrayList<>();
        Set<String> set = new HashSet<>();

        pq.offer(new int[] { 0, 0, nums1[0] + nums2[0] });

        while (!pq.isEmpty() && k > 0) {

            List<Integer> list = new ArrayList<>();
            int[] node = pq.poll();

            int i = node[0];
            int j = node[1];
            int sum = node[2];

            list.add(nums1[i]);
            list.add(nums2[j]);

            result.add(new ArrayList<>(list));
            String key1 = (i + 1) + "," + j;
            String key2 = i + "," + (j + 1);

            if (i + 1 < nums1.length && !set.contains(key1)) {
                set.add(key1);
                pq.offer(new int[] { i + 1, j, nums1[i + 1] + nums2[j] });
            }

            if (j + 1 < nums2.length && !set.contains(key2)) {
                set.add(key2);
                pq.offer(new int[] { i, j + 1, nums1[i] + nums2[j + 1] });
            }

            k--;

        }
        return result;
    }
}