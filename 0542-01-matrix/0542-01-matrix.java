class Solution {
    public int[][] updateMatrix(int[][] mat) {
        return bfs(mat);
    }

    int[][] bfs(int[][] mat) {

        Queue<int[]> queue = new LinkedList<>();
        boolean[][] visited = new boolean[mat.length][mat[0].length];
        int[][] result = new int[mat.length][mat[0].length];

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                if (mat[i][j] == 0) {
                    visited[i][j] = true;
                    queue.add(new int[] { i, j, 0 });
                }
            }
        }

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int k = 0; k < size; k++) {

                int[] node = queue.poll();

                int i = node[0];
                int j = node[1];
                int d = node[2];

                if (mat[i][j] == 1) {
                    result[i][j] = d;
                }
                if (i + 1 < mat.length && !visited[i + 1][j] && mat[i + 1][j] == 1) {
                    visited[i + 1][j] = true;
                    queue.add(new int[] { i + 1, j, d + 1 });
                }

                if (i - 1 >= 0 && !visited[i - 1][j] && mat[i - 1][j] == 1) {
                    visited[i - 1][j] = true;
                    queue.add(new int[] { i - 1, j, d + 1 });
                }

                if (j + 1 < mat[0].length && !visited[i][j + 1] && mat[i][j + 1] == 1) {
                    visited[i][j + 1] = true;
                    queue.add(new int[] { i, j + 1, d + 1 });
                }

                if (j - 1 >= 0 && !visited[i][j - 1] && mat[i][j - 1] == 1) {
                    visited[i][j - 1] = true;
                    queue.add(new int[] { i, j - 1, d + 1 });
                }

            }

        }
        return result;
    }
}