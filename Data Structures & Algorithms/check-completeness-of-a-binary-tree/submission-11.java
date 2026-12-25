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
    public boolean isCompleteTree(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        boolean sawMissingNode = false;
        while(!queue.isEmpty()) {
            int initalSize = queue.size();

            for(int i = 0; i < initalSize; i++) {
                TreeNode current = queue.poll();
                if(current.left != null && !sawMissingNode) {
                    queue.add(current.left);
                } else if(current.left != null) {
                    return false;
                } else {
                    sawMissingNode = true;
                }

                if(current.right != null && !sawMissingNode) {
                    queue.add(current.right);
                } else if(current.right != null) {
                    return false;
                } else {
                    sawMissingNode = true;
                }
            }
        }

        return true;
    }
}