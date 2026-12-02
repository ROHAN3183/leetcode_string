class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        return dfs(p, q);
    }

    boolean dfs(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }
        if(p==null||q==null){
            return false;
        }
        if(p.val!=q.val){
            return false;
        }


        if (!dfs(p.left, q.left)) {
            return false;
        }
        if (!dfs(p.right, q.right)) {
            return false;
        }

        return true;
    }
}