class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> queue = new LinkedList<>();
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int max = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {

                if (grid[i][j] == 2) {
                    queue.add(new int[] { i, j, 0 });
                    visited[i][j] = true;
                }
            }
        }

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int k = 0; k < size; k++) {
                int[] node = queue.poll();

                int i = node[0];
                int j = node[1];
                int time = node[2];

                max = Math.max(max, time);

                int[][] direction = new int[][] {
                        { 0, -1 }, { 0, 1 }, { -1, 0 }, { 1, 0 }
                };

                for (int d = 0; d < direction.length; d++) {
                    int row = i + direction[d][0];
                    int col = j + direction[d][1];

                    if (row >= 0 && col >= 0 && row < grid.length && col < grid[0].length && !visited[row][col]
                            && grid[row][col] == 1) {
                        visited[row][col] = true;
                        queue.add(new int[] { row, col, time + 1 });
                    }
                }

            }
        }
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    return -1;
                }
            }
        }
        return max;

    }
}