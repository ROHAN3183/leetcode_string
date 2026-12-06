class Solution {
    int min = 0;

    public int orangesRotting(int[][] grid) {
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        bfs(grid, visited);
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    return -1;
                }
            }
        }
        return min;

    }

    void bfs(int[][] grid, boolean[][] visited) {
        Queue<int[]> queue = new LinkedList<>();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 2) {
                    visited[i][j] = true;
                    queue.add(new int[] { i, j, 0 });
                }
            }
        }
        while (!queue.isEmpty()) {
            int[] node = queue.poll();
            int i = node[0];
            int j = node[1];
            int t = node[2];

            min = Math.max(min, t);
            if (i + 1 < grid.length && !visited[i + 1][j] && grid[i + 1][j] == 1) {
                visited[i + 1][j] = true;
                queue.add(new int[] { i + 1, j, t + 1 });
            }
            if (i - 1 >= 0 && !visited[i - 1][j] && grid[i - 1][j] == 1) {
                visited[i - 1][j] = true;
                queue.add(new int[] { i - 1, j, t + 1 });
            }
            if (j + 1 < grid[0].length && !visited[i][j + 1] && grid[i][j + 1] == 1) {
                visited[i][j + 1] = true;
                queue.add(new int[] { i, j + 1, t + 1 });
            }
            if (j - 1 >= 0 && !visited[i][j - 1] && grid[i][j - 1] == 1) {
                visited[i][j - 1] = true;
                queue.add(new int[] { i, j - 1, t + 1 });
            }

        }
        return;
    }
}