class TimeMap {
    private Map<String, List<ValueTimestamp>> keyToValueMap;

    public TimeMap() {
        this.keyToValueMap = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        this.keyToValueMap.computeIfAbsent(key, k -> new ArrayList<>());

        this.keyToValueMap.get(key).add(new ValueTimestamp(value, timestamp));
    }

    public String get(String key, int timestamp) {
        List<ValueTimestamp> list = this.keyToValueMap.get(key);

        if (list == null) {
            return "";
        }

        int index = bs(list, timestamp);

        return index < 0 ? "" : list.get(index).value();
    }

    private int bs(List<ValueTimestamp> list, int timestamp) {
        int left = 0;
        int right = list.size() - 1;

        while (left <= right) {
            int pivot = left + (right - left) / 2;

            if (list.get(pivot).timestamp() == timestamp) {
                return pivot;
            } else if (timestamp < list.get(pivot).timestamp()) {
                right = pivot - 1;
            } else {
                left = pivot + 1;
            }
        }

        return right;
    }

    private record ValueTimestamp(String value, int timestamp) {}
}
