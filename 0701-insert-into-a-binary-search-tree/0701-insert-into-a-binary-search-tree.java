class Solution {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode node = dfs(root, null, val);
        if (node == null) {
            return new TreeNode(val);
        }
        if (node.val < val) {
            node.right = new TreeNode(val);
        } else if (node.val > val) {
            node.left = new TreeNode(val);
        }
        return root;
    }

    TreeNode dfs(TreeNode root, TreeNode prev, int key) {
        if (root == null) {
            return prev;
        }
        if (root.val > key) {
            return dfs(root.left, root, key);
        }
        if (root.val < key) {
            return dfs(root.right, root, key);
        }
        return root;
    }
}