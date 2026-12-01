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
    private int result;
    public int diameterOfBinaryTree(TreeNode root) {
        result = 0;
        getHeight(root);
        return result;
    }

    public int getHeight(TreeNode root) {
        int lengthOfLeft = 0;
        if (root.left != null) {
            lengthOfLeft = 1 + getHeight(root.left);
        }

        int lengthOfRight = 0;
        if (root.right != null) {
            lengthOfRight = 1 + getHeight(root.right);
        }

        result = Math.max(result, lengthOfLeft + lengthOfRight);
        return Math.max(lengthOfLeft, lengthOfRight);
    }
}
