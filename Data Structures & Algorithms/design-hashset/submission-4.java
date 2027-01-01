class MyHashSet {
    private static final int HASH_KEY = 1023;
    private final List<Integer>[] hashTable;

    public MyHashSet() {
        this.hashTable = new List[HASH_KEY];
    }

    public void add(int key) {
        int hashKey = key % HASH_KEY;

        if (hashTable[hashKey] == null) {
            hashTable[hashKey] = new LinkedList<>();
        }

        for (int value : hashTable[hashKey]) {
            if (value == key) {
                return;
            }
        }
        hashTable[hashKey].add(key);
    }

    public void remove(int key) {
        int hashKey = key % HASH_KEY;
        if (hashTable[hashKey] == null) {
            return;
        }

        for (int i = 0; i < hashTable[hashKey].size(); i++) {
            int value = hashTable[hashKey].get(i);
            if (value == key) {
                hashTable[hashKey].remove(i);
            }
        }
    }

    public boolean contains(int key) {
        int hashKey = key % HASH_KEY;

        if (hashTable[hashKey] == null) {
            hashTable[hashKey] = new ArrayList<>();
        }

        for (int value : hashTable[hashKey]) {
            if (value == key) {
                return true;
            }
        }

        return false;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */