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
    public int widthOfBinaryTree(TreeNode root) {
        Deque<NodeValue> deque = new ArrayDeque<>();
        deque.add(new NodeValue(root, 0));

        int result = 0;
        while (!deque.isEmpty()) {
            int nodesAtLevel = deque.size();

            result = Math.max(result, deque.peekLast().location - deque.peekFirst().location + 1);
            for (int i = 0; i < nodesAtLevel; i++) {
                NodeValue nodeValue = deque.poll();
                if (nodeValue.node.left != null) {
                    deque.add(new NodeValue(nodeValue.node.left, nodeValue.location * 2 + 1));
                }

                if (nodeValue.node.right != null) {
                    deque.add(new NodeValue(nodeValue.node.right, nodeValue.location * 2 + 2));
                }
            }
        }

        return result;
    }

    record NodeValue(TreeNode node, int location) {}
}
