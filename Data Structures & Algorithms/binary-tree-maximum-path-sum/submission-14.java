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

    public int maxPathSum(TreeNode root) {
        this.result = root.val;
        findMaxPathSum(root);

        return this.result;

    }

    public int findMaxPathSum(TreeNode node) {

        int sum = node.val;

        Integer leftPath = null;
        if(node.left != null) {
            leftPath = findMaxPathSum(node.left);
            
            if(leftPath > 0) {
                sum += leftPath;
            }
        }

        Integer rightPath = null;
        if(node.right != null) {
            rightPath = findMaxPathSum(node.right);

            if(rightPath > 0) {
                sum += rightPath;
            }
        }

        result = Math.max(result, sum);

        if(leftPath == null && rightPath == null) {
            return node.val;
        } else if (leftPath == null) {
            return Math.max(node.val, node.val + rightPath);
        } else if (rightPath == null) {
            return Math.max(node.val, node.val + leftPath);
        } else {
            return Math.max(node.val, Math.max(node.val + rightPath, node.val + leftPath));
        }
    }
}
