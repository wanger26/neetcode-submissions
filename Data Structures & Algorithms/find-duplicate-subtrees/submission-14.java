class Solution {

    private List<TreeNode> result;
    private Map<String, Integer> keyToId;

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        // Time: O(n)
        // Space: O(n)
        this.result = new ArrayList<>();
        this.keyToId = new HashMap<>();

        Map<String, Integer> subtrees = new HashMap<>();
        inorder(root, subtrees);
        return result;
    }

    private int inorder(TreeNode node, Map<String, Integer> subtrees) {
        if(node == null) {
            return 0;
        }

        String subtreeKey = inorder(node.left, subtrees) + ", " + node.val + "," + inorder(node.right, subtrees);
        subtrees.put(subtreeKey, subtrees.getOrDefault(subtreeKey, 0) + 1);

        if(!keyToId.containsKey(subtreeKey)) {
            keyToId.put(subtreeKey, keyToId.size() + 1);
        }

        if(subtrees.get(subtreeKey) == 2) {
            result.add(node);
        }

        return keyToId.get(subtreeKey);
    }
}
