class Solution {
    List<List<String>> result;

    public List<List<String>> solveNQueens(int n) {
        result = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                board[i][j] = '.';
            }
        }
        dfs(board, 0, n);
        return result;
    }

    void dfs(char[][] board, int row, int n) {
        if (n == 0) {
            List<String> list = new ArrayList<>();
            for (int i = 0; i < board.length; i++) {
                StringBuilder str = new StringBuilder();
                for (int j = 0; j < board[0].length; j++) {
                    str.append(board[i][j]);
                }
                list.add(str.toString());
            }
            result.add(new ArrayList<>(list));
            return;
        }
        for (int i = 0; i < board[0].length; i++) {
            if (isvalid(board, row, i)) {
                board[row][i] = 'Q';
                dfs(board, row + 1, n - 1);
                board[row][i] = '.';
            }
        }
        return;
    }

    boolean isvalid(char[][] board, int row, int col) {
        //row
        for (int i = 0; i < board[0].length; i++) {
            if (board[row][i] == 'Q') {
                return false;
            }
        }
        //col
        for (int i = 0; i < board.length; i++) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }
        //left diagonal
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }
        //right diagonal
        for (int i = row, j = col; i >= 0 && j < board[0].length; i--, j++) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }
        return true;
    }
}