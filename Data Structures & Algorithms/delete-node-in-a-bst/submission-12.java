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
    public TreeNode deleteNode(TreeNode root, int key) {
        // 1. Node is leaf -> easy. Remove from parent
        // 2. Node is internal -> swap with leaf
        // 3. Node is root ->

        if (root == null) {
            return root;
        } else if (key < root.val) {
            root.left = deleteNode(root.left, key);
        } else if (root.val < key) {
            root.right = deleteNode(root.right, key);
        } else {
            if (root.right == null && root.left == null) {
                return null;
            } else if (root.right != null) {
                TreeNode smallest = smallest(root.right);
                root.val = smallest.val;
                root.right = deleteNode(root.right, smallest.val);
            } else {
                TreeNode biggest = biggest(root.left);
                root.val = biggest.val;
                root.left = deleteNode(root.left, biggest.val);
            }
        }

        return root;
    }

    private TreeNode smallest(TreeNode node) {
        if (node.left == null) {
            return node;
        }
        return smallest(node.left);
    }

    private TreeNode biggest(TreeNode node) {
        if (node.right == null) {
            return node;
        }
        return biggest(node.right);
    }
}