class CountSquares {

    private Map<Integer, Map<Integer, Integer>> colXToYValues;
    private Map<Integer, Map<Integer, Integer>> rowYToXValues;

    public CountSquares() {
        colXToYValues = new HashMap<>();
        rowYToXValues = new HashMap<>();
    }
    
    public void add(int[] point) {
        int row = point[0];
        int col = point[1];

        if(!colXToYValues.containsKey(col)) {
            colXToYValues.put(col, new HashMap<>());
        }

        if(!rowYToXValues.containsKey(row)) {
            rowYToXValues.put(row, new HashMap<>());
        }

        colXToYValues.get(col).put(row, colXToYValues.get(col).getOrDefault(row, 0) + 1);
        rowYToXValues.get(row).put(col, rowYToXValues.get(row).getOrDefault(col, 0) + 1);
    }
    
    public int count(int[] point) {
        int row = point[0];
        int col = point[1];

        if(!colXToYValues.containsKey(col) || !rowYToXValues.containsKey(row)) {
            return 0;
        }

        int result = 0;
        for(Map.Entry<Integer, Integer> yValueWithFreq : colXToYValues.get(col).entrySet()) {
            int rowValue = yValueWithFreq.getKey();
            int freq = yValueWithFreq.getValue();

            int distance = Math.abs(row - rowValue);
            System.out.println("rowValue: " + rowValue + "\tfreq: " + freq);

            if(distance == 0) {
                continue;
            }

            // Look Left
            if(rowYToXValues.get(row).containsKey(col - distance) && rowYToXValues.get(rowValue).containsKey(col - distance)) {
                System.out.println("rowYToXValues.get(row).get(col - distance): " + rowYToXValues.get(row).get(col - distance) + "\rowYToXValues.get(rowValue).get(col - distance): " + rowYToXValues.get(rowValue).get(col - distance));
                result += rowYToXValues.get(row).get(col - distance) * rowYToXValues.get(rowValue).get(col - distance) * freq;
            }

            // Look Right
            if(rowYToXValues.get(row).containsKey(col + distance) && rowYToXValues.get(rowValue).containsKey(col + distance)) {
                System.out.println("rowYToXValues.get(row).get(col + distance): " + rowYToXValues.get(row).get(col + distance) + "\rowrowYToXValues.get(rowValue).get(col + distance): " + rowYToXValues.get(rowValue).get(col + distance));
                result += rowYToXValues.get(row).get(col + distance) * rowYToXValues.get(rowValue).get(col + distance) * freq;
            }
        }

        return result;
    }
}
