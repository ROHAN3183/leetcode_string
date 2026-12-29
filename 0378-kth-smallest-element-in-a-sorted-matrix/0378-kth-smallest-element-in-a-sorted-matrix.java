class Solution {
    public int kthSmallest(int[][] arr, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));

        for (int i = 0; i < arr.length; i++) {
            pq.offer(new int[] { i, 0, arr[i][0] });
        }

        while (k > 0) {

            int[] node = pq.poll();

            int i = node[0];
            int j = node[1];
            int val = node[2];
            k--;
            
            if (k == 0) {
                return val;
            }
            if (j + 1 < arr[0].length) {
                pq.offer(new int[] { i, j + 1, arr[i][j + 1] });
            }

        }
        return -1;
    }
}