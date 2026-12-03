class Solution {
    HashMap<Integer, List<Integer>> map;

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        map = new HashMap<>();
        dfs(root, null);
        return bfs(target, k);

    }

    void dfs(TreeNode root, TreeNode prev) {
        if (root == null) {
            return;
        }
        List<Integer> list = new ArrayList<>();
        map.put(root.val, list);
        if (prev != null) {
            list.add(prev.val);
            map.put(root.val, list);
        }
        if (root.left != null) {
            list.add(root.left.val);
            map.put(root.val, list);
        }
        if (root.right != null) {
            list.add(root.right.val);
            map.put(root.val, list);
        }
        dfs(root.left, root);
        dfs(root.right, root);
        return;
    }

    List<Integer> bfs(TreeNode target, int k) {
        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> set = new HashSet<>();
        queue.add(target.val);
        set.add(target.val);
        List<Integer> result = new ArrayList<>();
        int level = 0;
        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                int val = queue.poll();

                List<Integer> list = map.get(val);

                if (level == k) {
                    result.add(val);

                }

                for (int v : list) {
                    if (!set.contains(v)) {
                        set.add(v);
                        queue.add(v);
                    }
                }

            }
            level++;
        }
        return result;

    }
}