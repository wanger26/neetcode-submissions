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

    private void preorder(TreeNode root, StringBuilder bldr) {
        if(root == null) {
            bldr.append("null").append(",");
            return;
        }

        bldr.append(root.val).append(",");
        preorder(root.left, bldr);
        preorder(root.right, bldr);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] values = data.split(",");
        return preorder(values, new int[1]);
    }

    private TreeNode preorder(String[] values, int[] index) {
        if(index[0] >= values.length || values[index[0]].equals("null")) {
            index[0]++;
            return null;
        }

        TreeNode node = new TreeNode(Integer.parseInt(values[index[0]++]));
        node.left = preorder(values, index);
        node.right = preorder(values, index);

        return node;
    }
}
