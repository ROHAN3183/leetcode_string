class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {

        List<List<Integer>> adj = new ArrayList<>();
        int[] color = new int[n + 1];
        Arrays.fill(color, -1);

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] node : dislikes) {

            int u = node[0];
            int v = node[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        for (int i = 1; i <= n; i++) {
            if (color[i] == -1) {
                color[i] = 0;
                if (!isValid(adj, i, color)) {
                    return false;
                }
            }
        }
        return true;
    }

    boolean isValid(List<List<Integer>> adj, int source, int[] color) {
        for (int neighbour : adj.get(source)) {
            if (color[neighbour] == -1) {
                color[neighbour] = 1 - color[source];
                if (!isValid(adj, neighbour, color)) {
                    return false;
                }
            } else if (color[neighbour] == color[source]) {
                return false;
            }
        }
        return true;
    }
}