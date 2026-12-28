class MyHashMap {
    private static final int HASH_KEY = 1027;

    private List<KeyPair>[] hashTable;

    public MyHashMap() {
        this.hashTable = new List[HASH_KEY];
    }

    public void put(int key, int value) {
        int hashKey = getHashKey(key);
        if (hashTable[hashKey] == null) {
            hashTable[hashKey] = new LinkedList<>();
        }
        remove(key);
        hashTable[hashKey].add(new KeyPair(key, value));
    }

    public int get(int key) {
        int hashKey = getHashKey(key);
        if (hashTable[hashKey] == null) {
            return -1;
        }

        for (KeyPair keyPair : hashTable[hashKey]) {
            if (keyPair.key() == key) {
                return keyPair.value();
            }
        }

        return -1;
    }

    public void remove(int key) {
        int hashKey = getHashKey(key);
        if (hashTable[hashKey] == null) {
            return;
        }

        for (int i = 0; i < hashTable[hashKey].size(); i++) {
            KeyPair keyPair = hashTable[hashKey].get(i);
            if (keyPair.key() == key) {
                hashTable[hashKey].remove(i);
                return;
            }
        }
    }

    private int getHashKey(int key) {
        return ((key % HASH_KEY) + HASH_KEY) % HASH_KEY;
    }

    private record KeyPair(int key, int value) {}
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */