class Solution {
    int sum = 0;

    public int rangeSumBST(TreeNode root, int low, int high) {
        dfs(root, low, high);
        return sum;
    }

    void dfs(TreeNode root, int low, int high) {
        if (root == null) {
            return;
        }
        dfs(root.left, low, high);
        if (root.val >= low && root.val <= high) {
            sum += root.val;
        }
        dfs(root.right, low, high);
        return;
    }
}