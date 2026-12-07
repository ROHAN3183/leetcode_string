class Solution {
    public boolean isBipartite(int[][] graph) {

        int[] color = new int[graph.length];
        Arrays.fill(color, -1);

        for (int i = 0; i < graph.length; i++) {

            if (color[i] == -1) {
                color[i] = 0;
                if (!isValid(graph, i, color)) {
                    return false;
                }
            }

        }
        return true;
    }

    boolean isValid(int[][] graph, int source, int[] color) {

        for (int neighbour : graph[source]) {

            if (color[neighbour] == -1) {

                color[neighbour] = 1 - color[source];

                if (!isValid(graph, neighbour, color)) {
                    return false;
                }

            } else if (color[source] == color[neighbour]) {
                return false;
            }

        }
        return true;
    }
}