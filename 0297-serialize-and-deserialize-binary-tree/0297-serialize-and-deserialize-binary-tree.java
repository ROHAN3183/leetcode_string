public class Codec {

    public String serialize(TreeNode root) {
        if (root == null) {
            return "";
        }
        StringBuilder str = new StringBuilder();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();

            if (node == null) {
                str.append("#");
                str.append(",");
            } else {
                str.append(node.val);
                str.append(",");
            }

            if (node != null) {
                queue.add(node.left);
                queue.add(node.right);
            }

        }
        str.deleteCharAt(str.length() - 1);
        return str.toString();
    }

    public TreeNode deserialize(String data) {
        if (data.length() <= 0) {
            return null;
        }
        String[] str = data.split(",");
        int idx = 0;
        Queue<TreeNode> queue = new LinkedList<>();
        TreeNode root = new TreeNode(Integer.parseInt(str[idx++]));
        queue.add(root);

        while (!queue.isEmpty() && idx < str.length) {

            TreeNode node = queue.poll();

            if (idx < str.length && str[idx].equals("#")) {
                node.left = null;
                idx++;
            } else if (idx < str.length && !str[idx].equals("#")) {
                TreeNode newNode = new TreeNode(Integer.parseInt(str[idx]));
                node.left = newNode;
                queue.add(newNode);
                idx++;
            }

            if (idx < str.length && str[idx].equals("#")) {
                node.right = null;
                idx++;
            } else if (idx < str.length && !str[idx].equals("#")) {
                TreeNode newNode = new TreeNode(Integer.parseInt(str[idx++]));
                node.right = newNode;
                queue.add(newNode);
            }

        }
        return root;
    }
}
