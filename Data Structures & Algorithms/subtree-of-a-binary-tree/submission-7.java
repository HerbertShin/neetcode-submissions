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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        boolean[] found = new boolean[1];
        findSubRoots(root, subRoot, found);
        return found[0];
    }

    private void findSubRoots(TreeNode root, TreeNode subRoot, boolean[] found) {
        if (root == null || found[0]) return;

        if (root.val == subRoot.val) {
            if (isSameTree(root, subRoot)) {
                found[0] = true;
                return;
            }
        }

        findSubRoots(root.left, subRoot, found);
        findSubRoots(root.right, subRoot, found);
    }

    private boolean isSameTree(TreeNode root, TreeNode subRoot) {
        if (root == null && subRoot == null) return true;
        if (root == null && subRoot != null) return false;
        if (root != null && subRoot == null) return false;
        if (root.val != subRoot.val) return false;

        return isSameTree(root.left, subRoot.left) && isSameTree(root.right, subRoot.right);
    }
}
