class Solution {
    public Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }

        Map<Node, Node> originalToCopy = new HashMap<>();
        Queue<Node> queue = new ArrayDeque<>();

        Node rootCopy = new Node(node.val);
        originalToCopy.put(node, rootCopy);
        queue.add(node);

        while (!queue.isEmpty()) {
            Node original = queue.poll();
            Node copy = originalToCopy.get(original);

            for (Node neighbor : original.neighbors) {
                Node neighborCopy = originalToCopy.get(neighbor);

                if (neighborCopy == null) {
                    neighborCopy = new Node(neighbor.val);
                    originalToCopy.put(neighbor, neighborCopy);
                    queue.add(neighbor);
                }

                copy.neighbors.add(neighborCopy);
            }
        }

        return rootCopy;
    }
}