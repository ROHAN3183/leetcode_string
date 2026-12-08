class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        boolean[] recPath = new boolean[graph.length];
        boolean[] visited = new boolean[graph.length];
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < graph.length; i++) {
            if (!visited[i]) {
                dfs(graph, i, visited, recPath);
            }
        }
        for (int i = 0; i < graph.length; i++) {
            if (!recPath[i]) {
                result.add(i);
            }
        }
        return result;
    }

    boolean dfs(int[][] graph, int source, boolean[] visited, boolean[] recPath) {
        visited[source] = true;
        recPath[source] = true;
        for (int neighbour : graph[source]) {
            if (!visited[neighbour]) {
                if (dfs(graph, neighbour, visited, recPath)) {
                    return true;
                }
            } else if (recPath[neighbour]) {
                return true;
            }
        }
        recPath[source] = false;
        return false;
    }
}