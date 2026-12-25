class Solution {
    public String getDirections(TreeNode root, int startValue, int destValue) {
        String startPath = find(root, startValue);
        String endPath = find(root, destValue);

        int startIndex = 0;
        int endIndex = 0;
        int sharedLength = Math.min(startPath.length(), endPath.length());
        while (startIndex < sharedLength && endIndex < sharedLength
            && startPath.charAt(startIndex) == endPath.charAt(endIndex)) {
            startIndex++;
            endIndex++;
        }

        StringBuilder result = new StringBuilder();
        while (startIndex < startPath.length()) {
            result.append('U');
            startIndex++;
        }

        while (endIndex < endPath.length()) {
            result.append(endPath.charAt(endIndex));
            endIndex++;
        }

        return result.toString();
    }

    private String find(TreeNode root, int target) {
        Queue<NodePath> queue = new LinkedList<>();
        queue.add(new NodePath(root, ""));

        while(!queue.isEmpty()) {
            NodePath nodePath = queue.poll();
            TreeNode node = nodePath.node();
            String path = nodePath.path();

            if(node.val == target) {
                return path;
            }

            if(node.left != null) {
                queue.add(new NodePath(node.left, path + "L"));
            }

            if(node.right != null) {
                queue.add(new NodePath(node.right, path + "R"));
            }
        }

        return "";
    }

    private record NodePath(TreeNode node, String path){}
}
