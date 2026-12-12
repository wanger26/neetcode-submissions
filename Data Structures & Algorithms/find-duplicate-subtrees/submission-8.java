class Solution {
    
    private Map<String, Integer> subtrees;
    private List<TreeNode> result;

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        subtrees = new HashMap<>();
        result = new LinkedList<>();
        preorder(root);

        return result;
    }

    private String preorder(TreeNode node) {
        if(node == null) {
            return "null";
        }

        String subtree = node.val + "," + preorder(node.left) + "," + preorder(node.right);
        subtrees.put(subtree, subtrees.getOrDefault(subtree, 0) + 1);

        if(subtrees.get(subtree) == 2) {
            result.add(node);
        }

        return subtree;
    }
}
