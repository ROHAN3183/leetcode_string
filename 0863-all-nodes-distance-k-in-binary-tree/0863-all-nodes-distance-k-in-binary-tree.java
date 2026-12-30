class Solution {
    HashMap<TreeNode, List<TreeNode>> map;

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        if (k == 0) {
            List<Integer> list = new ArrayList<>();
            list.add(target.val);
            return list;
        }
        map = new HashMap<>();
        dfs(root, null);
        return bfs(target, k);
    }

    void dfs(TreeNode root, TreeNode parent) {
        if (root == null) {
            return;
        }
        List<TreeNode> list = new ArrayList<>();
        if (parent != null) {
            list.add(parent);
        }
        if (root.left != null) {
            list.add(root.left);
            dfs(root.left, root);
        }
        if (root.right != null) {
            list.add(root.right);
            dfs(root.right, root);
        }
        if (!map.containsKey(root)) {
            map.put(root, list);
        }
        return;
    }

    List<Integer> bfs(TreeNode target, int k) {

        Queue<TreeNode> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        Set<TreeNode> visited = new HashSet<>();
        queue.add(target);
        visited.add(target);

        int level = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {

                TreeNode node = queue.poll();

                if (level == k) {
                    result.add(node.val);
                }

                for (TreeNode neighbour : map.get(node)) {
                    if (!visited.contains(neighbour)) {
                        visited.add(neighbour);
                        queue.add(neighbour);
                    }
                }
            }
            level++;
        }
        return result;

    }
}