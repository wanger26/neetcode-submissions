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
        int height = 0;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        boolean lastLevel = false;
        while(!queue.isEmpty()) {
            int size = queue.size();;
            int requiredSize = (int)Math.pow(2, height);

            if(size < requiredSize) {
                if(lastLevel) {
                    return false;
                }
                lastLevel = true;
            }

            boolean rowDone = false;
            for(int i = 0; i < size; i++) {
                TreeNode node = queue.poll();

                if((node.left != null || node.right != null) && rowDone) {
                    return false;
                }

                if(node.left != null) {
                    queue.add(node.left);
                } else {
                    rowDone = true;
                }

                if(rowDone && node.right != null) {
                    return false;
                } else if (node.right != null) {
                    queue.add(node.right);
                } else {
                    rowDone = true;
                }
            }

            height++;
        }

        return true;
    }
}