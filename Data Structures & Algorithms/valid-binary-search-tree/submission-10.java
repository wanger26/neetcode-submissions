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
    public boolean isValidBST(TreeNode root) {
        // Time: O(n)
        // Space: O(h)
        return isValidBST(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public boolean isValidBST(TreeNode node, int leftLimit, int rightLimit) {
        if (node == null) {
            return true;
        } else if (node.val <= leftLimit || node.val >= rightLimit) {
            return false;
        }

        return isValidBST(node.left, leftLimit, node.val)
            && isValidBST(node.right, node.val, rightLimit);
    }
}
