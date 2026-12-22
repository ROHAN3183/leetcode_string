class Solution {
  public void setZeroes(int[][] matrix) {
    char[][] arr = new char[matrix.length][matrix[0].length];

    for (int i = 0; i < matrix.length; i++) {
      for (int j = 0; j < matrix[0].length; j++) {

        if (matrix[i][j] == 0) {
          mark(arr, i, j);
        }

      }
    }

    for (int i = 0; i < arr.length; i++) {
      for (int j = 0; j < arr[0].length; j++) {
        if (arr[i][j] == '.') {
          matrix[i][j] = 0;
        }
      }
    }
    return;
  }

  void mark(char[][] arr, int row, int col) {
    for (int i = 0; i < arr[0].length; i++) {
      arr[row][i] = '.';
    }

    for (int i = 0; i < arr.length; i++) {
      arr[i][col] = '.';
    }
    return;
  }
}