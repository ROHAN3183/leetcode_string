class Solution {
    int max = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        dfs(root);
        return max;
    }

    int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int left = Math.max(0, dfs(root.left));
        int right = Math.max(0, dfs(root.right));

        int max1 = root.val + left + right;
        int max2 = root.val + left;
        int max3 = root.val + right;

        max = Math.max(max, Math.max(max1, Math.max(max2, max3)));

        return Math.max(max2, max3);
    }
}