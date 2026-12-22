class Solution {

    private Map<String, Integer> subTreeKeyToCount;
    private List<TreeNode> result;

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        subTreeKeyToCount = new HashMap<>();
        result = new ArrayList<>();
        inorder(root);
        return result;
    }

    private String inorder(TreeNode node) {
        if(node == null) {
            return "0";
        }

        String subtree = inorder(node.left) + "," + node.val + "," + inorder(node.right);
        subTreeKeyToCount.put(subtree, subTreeKeyToCount.getOrDefault(subtree, 0) + 1);
        if(subTreeKeyToCount.get(subtree) == 2) {
            result.add(node);
        }

        return subtree;
    }
}
