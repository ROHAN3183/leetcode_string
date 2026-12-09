class Solution {

    int[] parent;
    int[] rank;

    public int makeConnected(int n, int[][] connections) {

        if (connections.length < n - 1) {
            return -1;
        }

        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }

        int count = n;

        for (int[] edge : connections) {

            int u = edge[0];
            int v = edge[1];

            int parentU = find(u);
            int parentV = find(v);

            if (parentU != parentV) {
                union(parentU, parentV);
                count--;
            }
        }

        return count - 1;
    }

    void union(int x, int y) {

        int parentX = find(x);
        int parentY = find(y);

        if (rank[parentX] == rank[parentY]) {

            parent[parentX] = parentY;
            rank[parentY]++;

        } else if (rank[parentX] < rank[parentY]) {

            parent[parentX] = parentY;

        } else {

            parent[parentY] = parentX;
        }
    }

    int find(int x) {

        if (parent[x] == x) {
            return x;
        }

        return parent[x] = find(parent[x]);
    }
}
