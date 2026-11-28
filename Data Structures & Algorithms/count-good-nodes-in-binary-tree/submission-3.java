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
    public int goodNodes(TreeNode root) {

        // Time: O(n)
        // Space: O(h)
        return goodNodes(root, Integer.MIN_VALUE);
    }

    private int goodNodes(TreeNode node, int maxValue) {
        if (node == null) {
            return 0;
        }

        int result = 0;
        if (node.val >= maxValue) {
            result++;
        }

        return result + goodNodes(node.left, Math.max(maxValue, node.val))
            + goodNodes(node.right, Math.max(maxValue, node.val));
    }
}
