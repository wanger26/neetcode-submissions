class LRUCache {
    private final Node mostRecent = new Node();
    private final Node leastRecent = new Node();
    private final Map<Integer, Node> keyToNode = new HashMap<>();
    private final int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        mostRecent.nextNode = leastRecent;
        leastRecent.prevNode = mostRecent;
    }

    public int get(int key) {
        Node node = keyToNode.get(key);
        if (node == null) {
            return -1;
        }

        moveToMostRecent(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node node = keyToNode.get(key);
        if (node != null) {
            node.value = value;
            moveToMostRecent(node);
            return;
        }

        node = new Node();
        node.key = key;
        node.value = value;
        insertMostRecent(node);
        keyToNode.put(key, node);

        if (keyToNode.size() > capacity) {
            Node oldest = leastRecent.prevNode;
            unlink(oldest);
            keyToNode.remove(oldest.key);
        }
    }

    private void moveToMostRecent(Node node) {
        unlink(node);
        insertMostRecent(node);
    }

    private void unlink(Node node) {
        node.prevNode.nextNode = node.nextNode;
        node.nextNode.prevNode = node.prevNode;
    }

    private void insertMostRecent(Node node) {
        Node first = mostRecent.nextNode;

        node.prevNode = mostRecent;
        node.nextNode = first;
        mostRecent.nextNode = node;
        first.prevNode = node;
    }

    private static class Node {
        int key;
        int value;
        Node prevNode;
        Node nextNode;
    }
}