class Solution {
    public boolean isBalanced(TreeNode root) {
        int[] ans = dfs(root);
        if (ans[0] == 0) {
            return false;
        }
        return true;
    }

    int[] dfs(TreeNode root) {
        if (root == null) {
            return new int[] { 1, 0 };
        }
        int[] left = dfs(root.left);
        int[] right = dfs(root.right);

        if (left[0] == 0 || right[0] == 0 || Math.abs(left[1] - right[1]) > 1) {
            return new int[] { 0, 1 + Math.max(left[1], right[1]) };
        }
        return new int[] { 1, 1 + Math.max(left[1], right[1]) };
    }
}