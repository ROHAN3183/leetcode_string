class Solution {
    int[] parent;
    int[] rank;

    public int[] findRedundantConnection(int[][] edges) {
        parent = new int[edges.length + 1];
        rank = new int[edges.length + 1];

        for (int i = 1; i < parent.length; i++) {
            parent[i] = i;
            rank[i] = 0;
        }

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            int parentU = find(u);
            int parentV = find(v);

            if (parentU == parentV) {
                return new int[] { u, v };
            }

            union(u, v);

        }
        return new int[] {};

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