class Solution {
    Stack<Integer> stack;

    public int[] findOrder(int numCourses, int[][] prerequisites) {

        List<List<Integer>> adj = new ArrayList<>();
        stack = new Stack<>();
        boolean[] visited = new boolean[numCourses];
        boolean[] recPath = new boolean[numCourses];

        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] course : prerequisites) {
            int u = course[0];
            int v = course[1];
            adj.get(v).add(u);
        }

        for (int i = 0; i < numCourses; i++) {
            if (!visited[i]) {
                if (isCycle(adj, i, recPath, visited)) {
                    return new int[] {};
                }
            }
        }

        int[] ans = new int[stack.size()];
        int idx = 0;
        while (!stack.isEmpty()) {
            ans[idx++] = stack.pop();
        }

        return ans;
    }

    boolean isCycle(List<List<Integer>> adj, int source, boolean[] recPath, boolean[] visited) {
        recPath[source] = true;
        visited[source] = true;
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
        stack.push(source);
        return false;
    }
}