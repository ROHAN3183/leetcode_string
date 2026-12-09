
class Solution {

    public int removeStones(int[][] stones) {

        int n = stones.length;
        boolean[] visited = new boolean[n];

        int count = 0;

        for (int i = 0; i < n; i++) {

            if (!visited[i]) {
                dfs(stones, visited, i);
                count++;
            }
        }

        return n - count;
    }

    void dfs(int[][] stones, boolean[] visited, int index) {

        visited[index] = true;

        for (int i = 0; i < stones.length; i++) {

            if (!visited[i]) {

                if (stones[index][0] == stones[i][0] ||
                    stones[index][1] == stones[i][1]) {

                    dfs(stones, visited, i);
                }
            }
        }
    }
}
