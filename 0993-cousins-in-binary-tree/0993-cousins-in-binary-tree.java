class Solution {

    class Pair {
        TreeNode node;
        TreeNode parent;

        Pair(TreeNode node, TreeNode parent) {
            this.node = node;
            this.parent = parent;
        }
    }

    public boolean isCousins(TreeNode root, int x, int y) {

        Queue<Pair> queue = new LinkedList<>();
        queue.add(new Pair(root, null));
        int level = 0;
        TreeNode parentX = null;
        TreeNode parentY = null;
        int levelX = -1;
        int levelY = -1;
        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                Pair pair = queue.poll();

                TreeNode node = pair.node;
                TreeNode parent = pair.parent;
                int val = node.val;

                if (val == x) {
                    parentX = parent;
                    levelX = level;
                }
                if (val == y) {
                    parentY = parent;
                    levelY = level;
                }
                if (node.left != null) {
                    queue.add(new Pair(node.left, node));
                }
                if (node.right != null) {
                    queue.add(new Pair(node.right, node));
                }

            }
            level++;
        }
        if (parentX == parentY || levelX != levelY) {
            return false;
        }
        return true;
    }
}