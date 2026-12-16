class Solution {
    public String getDirections(TreeNode root, int startValue, int destValue) {
        List<Character> startPath = new ArrayList<>();
        pathToNode(root, startValue, startPath);

        List<Character> destPath = new ArrayList<>();
        pathToNode(root, destValue, destPath);

        int index = 0;
        while (index < Math.min(startPath.size(), destPath.size())
            && startPath.get(index) == destPath.get(index)) {
            index++;
        }

        StringBuilder result = new StringBuilder();
        for (int i = index; i < startPath.size(); i++) {
            result.append('U');
        }

        for (int i = index; i < destPath.size(); i++) {
            result.append(destPath.get(i));
        }

        return result.toString();
    }

    private boolean pathToNode(TreeNode node, int desiredValue, List<Character> path) {
        if (node == null) {
            return false;
        }

        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(node);
        TreeNode finished = null;

        while (!stack.isEmpty()) {
            TreeNode current = stack.peek();
            if (current.val == desiredValue) {
                return true;
            }

            // On the first visit, try the left child.
            if (finished == null && current.left != null) {
                path.add('L');
                stack.push(current.left);
            } else if (current.right != null && finished != current.right) {
                path.add('R');
                stack.push(current.right);
                finished = null;
            } else {
                // Both children are done or absent. Undo the move to this node.
                finished = stack.pop();
                if (!stack.isEmpty()) {
                    path.remove(path.size() - 1);
                }
            }
        }

        return false;
    }
}
