class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> adj = new ArrayList<>();
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] node : edges) {
            int u = node[0];
            int v = node[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        dfs(adj, source, visited);
        if (!visited[destination]) {
            return false;
        }
        return true;
    }

    void dfs(List<List<Integer>> adj, int node, boolean[] visited) {
        if (visited[node]) {
            return;
        }
        visited[node] = true;
        for (int neighbour : adj.get(node)) {
            if (!visited[neighbour]) {
                dfs(adj, neighbour, visited);
            }
        }
        return;
    }
}