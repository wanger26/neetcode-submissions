class Solution {
    public TreeNode recoverFromPreorder(String traversal) {
        int[] index = new int[] {0};
        return preorder(traversal, 0, index);
    }

    private TreeNode preorder(String traversal, int expectedDepth, int[] index) {
        int cursor = index[0];
        int depth = 0;

        while (cursor < traversal.length() && traversal.charAt(cursor) == '-') {
            depth++;
            cursor++;
        }

        if (depth != expectedDepth || cursor == traversal.length()) {
            return null;
        }

        int value = 0;
        while (cursor < traversal.length() && Character.isDigit(traversal.charAt(cursor))) {
            value = value * 10 + (traversal.charAt(cursor) - '0');
            cursor++;
        }

        index[0] = cursor;

        TreeNode node = new TreeNode(value);
        node.left = preorder(traversal, expectedDepth + 1, index);
        node.right = preorder(traversal, expectedDepth + 1, index);
        return node;
    }
}
