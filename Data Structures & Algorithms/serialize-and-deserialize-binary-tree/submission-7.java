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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder bldr = new StringBuilder();
        preorder(root, bldr);
        return bldr.toString();
    }

    private void preorder(TreeNode node, StringBuilder bldr) {
        if(node == null) {
            bldr.append("null").append(",");
            return;
        }

        bldr.append(node.val).append(",");
        preorder(node.left, bldr);
        preorder(node.right, bldr);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] nodes = data.split(",");
        int[] index = new int[]{0};

        return preorder(nodes, index);
    }

    private TreeNode preorder(String[] nodes, int[] index) {
        if(index[0] == nodes.length || nodes[index[0]].equals("null")) {
            index[0]++;
            return null;
        }

        TreeNode node = new TreeNode(Integer.valueOf(nodes[index[0]++]));
        node.left = preorder(nodes, index);
        node.right = preorder(nodes, index);

        return node;
    }
}
