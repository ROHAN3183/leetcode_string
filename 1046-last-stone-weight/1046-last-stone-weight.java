class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> Integer.compare(b, a));

        for (int i = 0; i < stones.length; i++) {
            pq.offer(stones[i]);
        }

        while (!pq.isEmpty()) {
            if (pq.size() == 1) {
                return pq.peek();
            } else {
                int first = pq.poll();
                int second = pq.poll();

                if (first - second > 0) {
                    pq.offer(first - second);
                }
            }
        }
        return 0;

    }
}