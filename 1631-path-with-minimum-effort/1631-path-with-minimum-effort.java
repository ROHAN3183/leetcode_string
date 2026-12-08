class Solution {
    public int minimumEffortPath(int[][] heights) {
        PriorityQueue<int[]> queue = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[2], b[2]));
        queue.add(new int[] { 0, 0, 0 });
        int[][] cost = new int[heights.length][heights[0].length];
        for (int i = 0; i < heights.length; i++) {
            Arrays.fill(cost[i], Integer.MAX_VALUE);
        }
        cost[0][0] = 0;
        while (!queue.isEmpty()) {
            int[] node = queue.poll();

            int i = node[0];
            int j = node[1];
            int w = node[2];

            if (i + 1 < heights.length && cost[i + 1][j] > Math.max(w, Math.abs(heights[i][j] - heights[i + 1][j]))) {
                cost[i + 1][j] = Math.max(w, Math.abs(heights[i][j] - heights[i + 1][j]));
                queue.add(new int[] { i + 1, j, cost[i + 1][j] });
            }

            if (i - 1 >= 0 && cost[i - 1][j] > Math.max(w, Math.abs(heights[i][j] - heights[i - 1][j]))) {
                cost[i - 1][j] = Math.max(w, Math.abs(heights[i][j] - heights[i - 1][j]));
                queue.add(new int[] { i - 1, j, cost[i - 1][j] });
            }

            if (j + 1 < heights[0].length
                    && cost[i][j + 1] > Math.max(w, Math.abs(heights[i][j] - heights[i][j + 1]))) {
                cost[i][j + 1] = Math.max(w, Math.abs(heights[i][j] - heights[i][j + 1]));
                queue.add(new int[] { i, j + 1, cost[i][j + 1] });
            }

            if (j - 1 >= 0 && cost[i][j - 1] > Math.max(w, Math.abs(heights[i][j] - heights[i][j - 1]))) {
                cost[i][j - 1] = Math.max(w, Math.abs(heights[i][j] - heights[i][j - 1]));
                queue.add(new int[] { i, j - 1, cost[i][j - 1] });
            }

        }
        return cost[cost.length - 1][cost[0].length - 1];
    }
}