class PrefixTree {

    private final Node root;

    public PrefixTree() {
         root = new Node();
    }

    public void insert(String word) {
        Node current = root;
        for(int i = 0; i < word.length(); i++) {
            char character = word.charAt(i);
            if(!current.children.containsKey(character)) {
                current.children.put(character, new Node());
            }
            current = current.children.get(character);
        }

        current.isWord = true;
    }

    public boolean search(String word) {
        Node current = root;
        for(int i = 0; i < word.length(); i++) {
            char character = word.charAt(i);
            if(!current.children.containsKey(character)) {
                return false;
            }

            current = current.children.get(character);
        }

        return current.isWord;
    }

    public boolean startsWith(String prefix) {
                Node current = root;
        for(int i = 0; i < prefix.length(); i++) {
            char character = prefix.charAt(i);
            if(!current.children.containsKey(character)) {
                return false;
            }

            current = current.children.get(character);
        }

        return true;
    }

    class Node {
        boolean isWord = false;
        Map<Character, Node> children = new HashMap<>();
    }
}
