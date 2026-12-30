class Solution {
    public boolean flipEquiv(TreeNode root1, TreeNode root2) {
        if (root1 == null && root2 == null) {
            return true;
        }
        if (root1 == null && root2 != null) {
            return false;
        }

        if (root1 != null && root2 == null) {
            return false;
        }

        if (root1.val != root2.val) {
            return false;
        }

        boolean withoutFlip1 = flipEquiv(root1.left, root2.left);
        boolean withoutFlip2 = flipEquiv(root1.right, root2.right);

        boolean option1 = withoutFlip1 && withoutFlip2;

        boolean withFlip1 = flipEquiv(root1.left, root2.right);
        boolean withFlip2 = flipEquiv(root1.right, root2.left);

        boolean option2 = withFlip1 && withFlip2;

        return option1 || option2;
    }

}