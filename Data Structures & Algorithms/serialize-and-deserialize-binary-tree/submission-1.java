/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

public class Codec {
    public String serialize(TreeNode root) {
        if (root == null) return "";

        StringBuilder sb = new StringBuilder();
        Queue<TreeNode> queue = new LinkedList();

        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();

            if (node == null) {
                sb.append("n#");
            } else {
                sb.append(node.val).append("#");
                queue.add(node.left);
                queue.add(node.right);
            }
        }

        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) { // 1#n#2#n#n#
        if (data.isEmpty()) return null;

        int index = 1;
        String[] values = data.split("#");

        Queue<TreeNode> queue = new LinkedList<>();
        TreeNode root = new TreeNode(Integer.parseInt(values[0]));

        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();

            if (!values[index].equals("n")) {
                node.left = new TreeNode(Integer.parseInt(values[index]));
                queue.add(node.left);
            }

            index ++;

            if (!values[index].equals("n")) {
                node.right = new TreeNode(Integer.parseInt(values[index]));
                queue.add(node.right);
            }

            index ++;
        }

        return root;
    }
}
