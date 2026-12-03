class Solution {
    public String getDirections(TreeNode root, int startValue, int destValue) {

        TreeNode node = dfs(root, startValue, destValue);

        StringBuilder source = new StringBuilder();
        StringBuilder destination = new StringBuilder();

        shortestPath(node, startValue, source);
        shortestPath(node, destValue, destination);

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < source.length(); i++) {
            result.append('U');
        }

        result.append(destination);

        return result.toString();
    }

    TreeNode dfs(TreeNode root, int p, int q) {
        if (root == null) {
            return null;
        }

        TreeNode left = dfs(root.left, p, q);
        TreeNode right = dfs(root.right, p, q);

        if (root.val == p || root.val == q) {
            return root;
        }

        if (left != null && right != null) {
            return root;
        }

        if (left != null) {
            return left;
        }

        if (right != null) {
            return right;
        }

        return null;
    }

    boolean shortestPath(TreeNode root, int target, StringBuilder str) {
        if (root == null) {
            return false;
        }

        if (root.val == target) {
            return true;
        }

        str.append('L');
        if (shortestPath(root.left, target, str)) {
            return true;
        }
        str.deleteCharAt(str.length() - 1);

        str.append('R');
        if (shortestPath(root.right, target, str)) {
            return true;
        }
        str.deleteCharAt(str.length() - 1);

        return false;
    }
}