class Solution {
    public void solve(char[][] grid) {

        for (int i = 0; i < grid[0].length; i++) {
            if (grid[0][i] == 'O') {
                dfs(grid, 0, i);
            }
        }
        for (int i = 0; i < grid[0].length; i++) {
            if (grid[grid.length - 1][i] == 'O') {
                dfs(grid, grid.length - 1, i);
            }
        }
        for (int i = 0; i < grid.length; i++) {
            if (grid[i][0] == 'O') {
                dfs(grid, i, 0);
            }
        }
        for (int i = 0; i < grid.length; i++) {
            if (grid[i][grid[0].length - 1] == 'O') {
                dfs(grid, i, grid[0].length - 1);
            }
        }
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 'V') {
                    grid[i][j] = 'O';
                } else {
                    grid[i][j] = 'X';
                }
            }
        }
        return;
    }

    void dfs(char[][] grid, int i, int j) {
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] == 'X' || grid[i][j] == 'V') {
            return;
        }
        grid[i][j] = 'V';

        dfs(grid, i + 1, j);
        dfs(grid, i - 1, j);
        dfs(grid, i, j - 1);
        dfs(grid, i, j + 1);

        return;
    }
}