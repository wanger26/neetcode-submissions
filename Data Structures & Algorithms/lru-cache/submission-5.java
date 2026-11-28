class LRUCache {

    private final LinkedHashMap<Integer, Integer> keyToValue;
    private int capacity;

    public LRUCache(int capacity) {
        keyToValue = new LinkedHashMap<>(16, 0.75f, true);
        this.capacity = capacity;
    }
    
    public int get(int key) {
        return keyToValue.getOrDefault(key, -1);
    }
    
    public void put(int key, int value) {
        if(keyToValue.containsKey(key)) {
            keyToValue.remove(key);
        }

        keyToValue.put(key, value);

        if(keyToValue.size() > capacity) {
            int leastRecentlyUsed = keyToValue.keySet().iterator().next();
            keyToValue.remove(leastRecentlyUsed);
        }
    }
}
