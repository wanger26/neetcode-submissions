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
        result = Integer.MAX_VALUE;

        inorder(root, null);

        return result;        
    }

    private TreeNode inorder(TreeNode current, TreeNode prev) {
        if(current == null) {
            return prev;
        }

        prev = inorder(current.left, prev);
        if(prev != null) {
            result = Math.min(result, current.val - prev.val);
        }

        return inorder(current.right, current);
    }
}
