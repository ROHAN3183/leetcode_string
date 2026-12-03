class Solution {
    class Pair {
        TreeNode node;
        int pos;
        int level;

        Pair(TreeNode node, int pos, int level) {
            this.node = node;
            this.pos = pos;
            this.level = level;
        }
    }

    public List<List<Integer>> verticalTraversal(TreeNode root) {
        return bfs(root);
    }

    List<List<Integer>> bfs(TreeNode root) {
        HashMap<Integer, List<int[]>> map = new HashMap<>();
        List<List<Integer>> result = new ArrayList<>();
        Queue<Pair> queue = new LinkedList<>();
        queue.add(new Pair(root, 0, 0));
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                Pair pair = queue.poll();

                TreeNode newNode = pair.node;
                int pos = pair.pos;
                int level = pair.level;
                min = Math.min(min, pos);
                max = Math.max(max, pos);

                if (map.containsKey(pos)) {
                    List<int[]> list = map.get(pos);
                    int value = newNode.val;
                    list.add(new int[] { value, level });
                    map.put(pos, list);
                } else {
                    List<int[]> list = new ArrayList<>();
                    int value = newNode.val;
                    list.add(new int[] { value, level });
                    map.put(pos, list);
                }
                if (newNode.left != null) {
                    queue.add(new Pair(newNode.left, pos - 1, level + 1));
                }
                if (newNode.right != null) {
                    queue.add(new Pair(newNode.right, pos + 1, level + 1));
                }
            }
        }
        for (int i = min; i <= max; i++) {
            List<int[]> list = map.get(i);

            list.sort((a, b) -> {
                if (a[1] != b[1]) {
                    return Integer.compare(a[1], b[1]);
                }
                return Integer.compare(a[0], b[0]);
            });

            List<Integer> temp = new ArrayList<>();

            for (int j = 0; j < list.size(); j++) {
                temp.add(list.get(j)[0]);
            }

            result.add(new ArrayList<>(temp));
        }

        return result;
    }
}