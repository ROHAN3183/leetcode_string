class Solution {
    public int longestSubarray(int[] nums, int limit) {
        
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
                (a, b) -> Integer.compare(b[0], a[0]));

        int i = 0;
        int j = 0;
        int max = 0;

        while (j < nums.length) {

            minHeap.offer(new int[] { nums[j], j });
            maxHeap.offer(new int[] { nums[j], j });

            while (maxHeap.peek()[0] - minHeap.peek()[0] > limit) {
                i++;
                while (!maxHeap.isEmpty() && maxHeap.peek()[1] < i) {
                    maxHeap.poll();
                }
                while (!minHeap.isEmpty() && minHeap.peek()[1] < i) {
                    minHeap.poll();
                }
            }
            max = Math.max(max, j - i + 1);
            j++;
        }
        return max;
    }
}