class Solution {
    public void solve(char[][] board) {

        boolean[][] visited = new boolean[board.length][board[0].length];


        for (int i = 0; i < board[0].length; i++) {
            if (board[0][i] == 'O') {
                dfs(board, 0, i, visited);
            }
            if (board[board.length - 1][i] == 'O') {
                dfs(board, board.length - 1, i, visited);
            }
        }

        for (int i = 0; i < board.length; i++) {
            if (board[i][0] == 'O') {
                dfs(board, i, 0, visited);
            }
            if (board[i][board[0].length - 1] == 'O') {
                dfs(board, i, board[0].length - 1, visited);
            }
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {

                if (visited[i][j]) {
                    board[i][j] = 'O';
                }
                else{
                    board[i][j]='X';
                }
            }
        }
        return;
    }

    void dfs(char[][] board, int i, int j, boolean[][] visited) {
        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length || board[i][j] == 'X'||visited[i][j]) {
            return;
        }
        visited[i][j] = true;
        if (i + 1 < board.length && !visited[i + 1][j] && board[i + 1][j] == 'O') {
            dfs(board, i + 1, j, visited);
        }

        if (i - 1 >= 0 && !visited[i - 1][j] && board[i - 1][j] == 'O') {
            dfs(board, i - 1, j, visited);
        }

        if (j + 1 < board[0].length && !visited[i][j + 1] && board[i][j + 1] == 'O') {
            dfs(board, i, j + 1, visited);
        }

        if (j - 1 >= 0 && !visited[i][j - 1] && board[i][j - 1] == 'O') {
            dfs(board, i, j - 1, visited);
        }
        return;
    }
}