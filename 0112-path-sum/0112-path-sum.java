class Solution {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return dfs(root, 0, targetSum);
    }

    boolean dfs(TreeNode root, int sum, int target) {
        if (root == null) {
            return false;
        }
        if (root.left == null && root.right == null) {
            if (sum + root.val == target) {
                return true;
            }
            return false;
        }
        return dfs(root.left, sum + root.val, target) || dfs(root.right, sum + root.val, target);
    }
}