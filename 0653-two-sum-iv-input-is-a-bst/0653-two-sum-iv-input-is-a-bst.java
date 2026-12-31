class Solution {
    Set<Integer> set;

    public boolean findTarget(TreeNode root, int k) {
        set = new HashSet<>();
        return dfs(root, k);
    }

    boolean dfs(TreeNode root, int k) {
        if (root == null) {
            return false;
        }
        boolean left = dfs(root.left, k);

        if (set.contains(k - root.val)) {
            return true;
        }
        set.add(root.val);
        boolean right = dfs(root.right, k);

        return left || right;
    }
}