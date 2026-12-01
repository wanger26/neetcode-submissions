/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        Map<Node, Node> originalToCopy = new HashMap<>();

        Queue<Node> toCopy = new LinkedList<>();
        toCopy.add(node);

        while(!toCopy.isEmpty()) {

            Node original = toCopy.poll();

            if(original == null || originalToCopy.containsKey(original)) {
                continue;
            }

            Node copy = new Node(original.val);
            originalToCopy.put(original, copy);

            for(Node neighbor : original.neighbors) {
                if(originalToCopy.containsKey(neighbor)) {
                    Node neighborCopy = originalToCopy.get(neighbor);
                    neighborCopy.neighbors.add(copy);
                    copy.neighbors.add(neighborCopy);
                } else {
                    toCopy.add(neighbor);
                }
            }
        }

        return originalToCopy.get(node);
    }
}