class Solution {
    private Map<String, Integer> subTreeKeyToCount;
    private Map<String, Integer> subTreeToId;
    private List<TreeNode> result;

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        subTreeKeyToCount = new HashMap<>();
        subTreeToId = new HashMap<>();
        result = new ArrayList<>();
        inorder(root);
        return result;
    }

    private int inorder(TreeNode node) {
        if (node == null) {
            return 0;
        }

        String subtree = inorder(node.left) + "," + node.val + "," + inorder(node.right);
        subTreeKeyToCount.put(subtree, subTreeKeyToCount.getOrDefault(subtree, 0) + 1);
        if (subTreeKeyToCount.get(subtree) == 2) {
            result.add(node);
        }

        if(!subTreeToId.containsKey(subtree)) {
            subTreeToId.put(subtree, subTreeToId.size() + 1);
        }

        return subTreeToId.get(subtree);
    }
}
