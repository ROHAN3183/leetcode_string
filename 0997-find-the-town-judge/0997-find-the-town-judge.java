class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] outDegree = new int[n + 1];
        int[] inDegree = new int[n + 1];
        for (int[] node : trust) {
            int i = node[0];
            int j = node[1];
            outDegree[i]++;
            inDegree[j]++;
        }
        for (int i = 1; i < n + 1; i++) {
            if (outDegree[i] == 0 && inDegree[i] == n - 1) {
                return i;
            }
        }
        return -1;
    }
}