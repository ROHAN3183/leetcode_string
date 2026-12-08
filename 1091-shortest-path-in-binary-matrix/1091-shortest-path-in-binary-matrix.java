class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        if (grid[0][0] == 1) {
            return -1;

        }
        return bfs(grid);
    }

    int bfs(int[][] grid) {
        Queue<int[]> queue = new LinkedList<>();
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        visited[0][0] = true;
        queue.add(new int[] { 0, 0, 1 });

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int k = 0; k < size; k++) {
                int[] node = queue.poll();
                int i = node[0];
                int j = node[1];
                int cost = node[2];
                if (i == grid.length - 1 && j == grid[0].length - 1) {
                    return cost;
                }
                if (i - 1 >= 0 && !visited[i - 1][j] && grid[i - 1][j] == 0) {
                    visited[i - 1][j] = true;
                    queue.add(new int[] { i - 1, j, cost + 1 });
                }

                if (i + 1 < grid.length && !visited[i + 1][j] && grid[i + 1][j] == 0) {
                    visited[i + 1][j] = true;
                    queue.add(new int[] { i + 1, j, cost + 1 });
                }

                if (j - 1 >= 0 && !visited[i][j - 1] && grid[i][j - 1] == 0) {
                    visited[i][j - 1] = true;
                    queue.add(new int[] { i, j - 1, cost + 1 });
                }

                if (j + 1 < grid[0].length && !visited[i][j + 1] && grid[i][j + 1] == 0) {
                    visited[i][j + 1] = true;
                    queue.add(new int[] { i, j + 1, cost + 1 });
                }

                if (i - 1 >= 0 && j - 1 >= 0 && !visited[i - 1][j - 1] && grid[i - 1][j - 1] == 0) {
                    visited[i - 1][j - 1] = true;
                    queue.add(new int[] { i - 1, j - 1, cost + 1 });
                }

                if (i - 1 >= 0 && j + 1 < grid[0].length && !visited[i - 1][j + 1] && grid[i - 1][j + 1] == 0) {
                    visited[i - 1][j + 1] = true;
                    queue.add(new int[] { i - 1, j + 1, cost + 1 });
                }

                if (i + 1 < grid.length && j - 1 >= 0 && !visited[i + 1][j - 1] && grid[i + 1][j - 1] == 0) {
                    visited[i + 1][j - 1] = true;
                    queue.add(new int[] { i + 1, j - 1, cost + 1 });
                }

                if (i + 1 < grid.length && j + 1 < grid[0].length && !visited[i + 1][j + 1]
                        && grid[i + 1][j + 1] == 0) {
                    visited[i + 1][j + 1] = true;
                    queue.add(new int[] { i + 1, j + 1, cost + 1 });
                }

            }
        }
        return -1;

    }
}