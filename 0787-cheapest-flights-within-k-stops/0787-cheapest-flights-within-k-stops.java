class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < flights.length; i++) {

            int u = flights[i][0];
            int v = flights[i][1];
            int w = flights[i][2];

            adj.get(u).add(new int[] { v, w });

        }

        Queue<int[]> queue = new LinkedList<>();
        int[] cost = new int[n];
        Arrays.fill(cost, Integer.MAX_VALUE);
        cost[src] = 0;

        queue.add(new int[] { src, 0, 0 });
        int min = Integer.MAX_VALUE;

        while (!queue.isEmpty()) {
            int[] node = queue.poll();

            int source = node[0];
            int totalcost = node[1];
            int stop = node[2];

            if (source == dst && stop <= k + 1) {
                min = Math.min(min, totalcost);
            }

            for (int[] neighbour : adj.get(source)) {
                int v = neighbour[0];
                int w = neighbour[1];
                if (stop <= k + 1 && cost[v] > totalcost + w) {
                    cost[v] = totalcost + w;
                    queue.add(new int[] { v, totalcost + w, stop + 1 });
                }
            }
        }
        if (min == Integer.MAX_VALUE) {
            return -1;
        }
        return min;
    }
}