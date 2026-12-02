
class Solution {
    public boolean isSymmetric(TreeNode root) {
        return dfs(root, root);
    }

    boolean dfs(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }
        if (p == null || q == null) {
            return false;
        }
        if (p.val != q.val) {
            return false;
        }
        if (p.val != q.val) {
            return false;
        }
        if (!dfs(p.left, q.right)) {
            return false;
        }
        if (!dfs(p.right, q.left)) {
            return false;
        }
        return true;
    }
}