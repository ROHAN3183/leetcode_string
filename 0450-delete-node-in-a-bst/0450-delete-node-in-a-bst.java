class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {
        return dfs(root, key);
    }

    TreeNode dfs(TreeNode root, int key) {
        if (root == null) {
            return null;
        }
        if (root.val > key) {
            root.left = dfs(root.left, key);
        } else if (root.val < key) {
            root.right = dfs(root.right, key);
        } else {
            if (root.left == null && root.right == null) {
                return null;
            } else if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            } else {
                root.val = InorderSucessor(root.right);
                root.right = dfs(root.right, root.val);
            }
        }
        return root;
    }

    int InorderSucessor(TreeNode root) {
        while (root.left != null) {
            root = root.left;
        }
        return root.val;
    }
}