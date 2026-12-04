public class Codec {
    public String serialize(TreeNode root) {

        Queue<TreeNode> queue = new LinkedList<>();
        StringBuilder str = new StringBuilder();

        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();

            if (node == null) {
                str.append("N").append(",");
                continue;
            }
            str.append(node.val).append(",");

            queue.add(node.left);
            queue.add(node.right);

        }
        str.deleteCharAt(str.length() - 1);
        return str.toString();
    }

    public TreeNode deserialize(String data) {
        if (data.equals("N"))
            return null;
        Queue<TreeNode> queue = new LinkedList<>();
        int idx = 0;
        String[] list = data.split(",");
        TreeNode node = new TreeNode(Integer.parseInt(list[0]));
        queue.add(node);
        idx++;
        while (!queue.isEmpty() && idx < list.length) {
            TreeNode parent = queue.poll();

            if (idx < list.length && !list[idx].equals("N")) {
                parent.left = new TreeNode(Integer.parseInt(list[idx++]));
                queue.add(parent.left);

            } else {
                idx++;
            }
            if (idx < list.length && !list[idx].equals("N")) {
                parent.right = new TreeNode(Integer.parseInt(list[idx++]));
                queue.add(parent.right);
            } else {
                idx++;
            }

        }
        return node;
    }
}
