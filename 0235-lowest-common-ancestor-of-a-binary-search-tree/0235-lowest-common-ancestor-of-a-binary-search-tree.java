class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        int a = Math.min(p.val, q.val);
        int b = Math.max(p.val, q.val);
        return dfs(root, a, b);
    }

    TreeNode dfs(TreeNode root, int p, int q) {
        if (root.val > p && root.val < q) {
            return root;
        }
        if (root.val < p) {
            return dfs(root.right, p, q);
        }
        if (root.val > q) {
            return dfs(root.left, p, q);
        }
        return root;
    }
}