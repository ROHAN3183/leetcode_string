class Solution {
    public int numIslands(char[][] grid) {
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (!visited[i][j] && grid[i][j] == '1') {
                    dfs(grid, visited, i, j);
                    count++;
                }
            }
        }
        return count;
    }

    void dfs(char[][] grid, boolean[][] visited, int i, int j) {
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || visited[i][j] || grid[i][j] == '0') {
            return;
        }
        visited[i][j] = true;
        int[][] direction = new int[][] { { 0, -1 }, { -1, 0 }, { 1, 0 }, { 0, 1 } };

        for (int k = 0; k < direction.length; k++) {
            if (i + direction[k][0] >= 0 && i + direction[k][0] < grid.length &&
                    j + direction[k][1] >= 0 && j + direction[k][1] < grid[0].length) {

                int row = i + direction[k][0];
                int col = j + direction[k][1];

                if (!visited[row][col] && grid[row][col] == '1') {
                    dfs(grid, visited, row, col);
                }

            }
        }
        return;
    }
}