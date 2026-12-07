class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();

        boolean[] recPath = new boolean[numCourses];
        boolean[] visited = new boolean[numCourses];

        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] values : prerequisites) {
            int u = values[0];
            int v = values[1];
            adj.get(v).add(u);

        }

        for (int i = 0; i < numCourses; i++) {
            if (!visited[i]) {
                if (isCycle(adj, i, recPath, visited)) {
                    return false;
                }
            }
        }
        return true;
    }

    boolean isCycle(List<List<Integer>> adj, int source, boolean[] recPath, boolean[] visited) {

        visited[source] = true;
        recPath[source] = true;

        for (int neighbour : adj.get(source)) {
            if (!visited[neighbour]) {
                if (isCycle(adj, neighbour, recPath, visited)) {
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