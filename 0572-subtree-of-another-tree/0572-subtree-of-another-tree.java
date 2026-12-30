class Solution {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        return dfs(root, subRoot);
    }

    boolean dfs(TreeNode root, TreeNode subRoot) {
        if (isvalid(root, subRoot)) {
            return true;
        }
        boolean left = false;
        boolean right = false;
        if (root.left != null) {
            left = dfs(root.left, subRoot);
        }
        if (root.right != null) {
            right = dfs(root.right, subRoot);
        }

        return left || right;
    }

    boolean isvalid(TreeNode root, TreeNode subRoot) {

        if (root == null && subRoot == null) {
            return true;
        }
        if (root != null && subRoot == null) {
            return false;
        }
        if (root == null && subRoot != null) {
            return false;
        }
        if (root.val != subRoot.val) {
            return false;
        }
        return isvalid(root.left, subRoot.left) && isvalid(root.right, subRoot.right);
    }
}