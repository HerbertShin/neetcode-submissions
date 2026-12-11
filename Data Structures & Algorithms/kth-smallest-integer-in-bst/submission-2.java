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

class Solution {
    public int kthSmallest(TreeNode root, int k) {
        int[] count = new int[]{k, -1};
        dfs(root, count);
        return count[1];
    }

    private void dfs(TreeNode root, int[] count) {
        if (root == null) return;

        dfs(root.left, count);
        
        count[0] -= 1;
        
        if (count[0] == 0) {
            count[1] = root.val;
            return;
        }

        dfs(root.right, count);
    }
}
