class Solution {

    List<TreeNode> result;
    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        // Time: O(n)
        // Space: O(n)
        this.result = new ArrayList<>();
        Map<String, Integer> subtrees = new HashMap<>();
        inorder(root, subtrees);
        return result;
    }

    private String inorder(TreeNode node, Map<String, Integer> subtrees) {
        if(node == null) {
            return "null,";
        }

        String subtree = inorder(node.left, subtrees) + ", " + node.val + "," + inorder(node.right, subtrees) + ",";
        subtrees.put(subtree, subtrees.getOrDefault(subtree, 0) + 1);

        if(subtrees.get(subtree) == 2) {
            result.add(node);
        }

        return subtree;
    }
}
