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

    private int index;

    public int kthSmallest(TreeNode root, int k) {

        // Time: O(k)
        // Space: O(h)
        this.index = 0;
        return inorder(root, k);
    }

    public int inorder(TreeNode root, int k) {
        if (root == null) {
            return -1;
        }

        int result = inorder(root.left, k);
        if(result != -1) {
            return result;
        } else if (index + 1 == k) {
            return root.val;
        }
        index++;
        return inorder(root.right, k);
    }
}
