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

    private int inorderIndex;
    private int preorderIndex;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        this.inorderIndex = 0;
        this.preorderIndex = 0;
        return inorder(preorder, inorder, Integer.MAX_VALUE);
    }

    public TreeNode inorder(int[] preorder, int[] inorder, int rightLimit) {
        if(preorderIndex == preorder.length) {
            return null;
        } else if (inorder[inorderIndex] == rightLimit) {
            inorderIndex++;
            return null;
        }

        TreeNode node = new TreeNode(preorder[preorderIndex]);
        node.left = inorder(preorder, inorder, preorder[preorderIndex++]);
        node.right = inorder(preorder, inorder, rightLimit);

        return node;
    }
}
