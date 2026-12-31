class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) {
            return null;
        }

        if (root.val == key) {
            if (root.left == null && root.right == null) {
                return null;
            } else if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            } else {
                TreeNode node = InorderSucessor(root.right);
                root.val = node.val;
                root.right = deleteNode(root.right, node.val);
            }

        } else if (root.val < key) {
            root.right = deleteNode(root.right, key);
        } else {
            root.left = deleteNode(root.left, key);
        }
        return root;
    }

    TreeNode InorderSucessor(TreeNode root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }
}