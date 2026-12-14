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

    public int minDiffInBST(TreeNode root) {
        this.result = Integer.MAX_VALUE;
        inorder(root);
        return result;
    }

    private int[] inorder(TreeNode node) {
        int leftMin = Integer.MAX_VALUE;

        int currentValue = node.val;

        if (node.left != null) {
            int[] left = inorder(node.left);
            result = Math.min(result, currentValue - left[1]);
            leftMin = left[0];
        }

        int rightMax = Integer.MIN_VALUE;
        if (node.right != null) {
            int[] right = inorder(node.right);
            result = Math.min(result, right[0] - currentValue);
            rightMax = right[1];
        }

        return new int[] {Math.min(leftMin, currentValue), Math.max(rightMax, currentValue)};
    }
}
