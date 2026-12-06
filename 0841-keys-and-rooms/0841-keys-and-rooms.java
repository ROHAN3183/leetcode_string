class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {

        int V = rooms.size();
        List<List<Integer>> adj = new ArrayList<>();
        boolean[] visited = new boolean[V];

        for (int i = 0; i < rooms.size(); i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < rooms.size(); i++) {
            int size = rooms.get(i).size();
            for (int j = 0; j < size; j++) {
                adj.get(i).add(rooms.get(i).get(j));
            }
        }

        dfs(adj, 0, visited);

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                return false;
            }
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