class Solution {
    public int openLock(String[] deadends, String target) {
        Set<String> deadendSet = new HashSet<>();
        for (String deadend : deadends) {
            deadendSet.add(deadend);
        }

        Set<String> visited = new HashSet<>();
        Queue<int[]> queue = new LinkedList<>();
        int[] inital = new int[4];
        visited.add("0000");
        queue.add(inital);

        int result = 0;
        while (!queue.isEmpty()) {
            int initalSize = queue.size();

            for (int i = 0; i < initalSize; i++) {
                int[] combo = queue.poll();
                String comboString = comboToString(combo);
                if (deadendSet.contains(comboString)) {
                    continue;
                } else if (comboString.equals(target)) {
                    return result;
                }

                for (int j = 0; j < 4; j++) {
                    int[] nextCombo = combo.clone();
                    nextCombo[j] = (nextCombo[j] + 1) % 10;
                    if (visited.add(comboToString(nextCombo))) {
                        queue.add(nextCombo);
                    }

                    nextCombo = combo.clone();
                    nextCombo[j] = (((nextCombo[j] - 1) % 10) + 10) % 10;
                    if (visited.add(comboToString(nextCombo))) {
                        queue.add(nextCombo);
                    }
                }
            }

            result++;
        }

        return -1;
    }

    private String comboToString(int[] combo) {
        return "" + combo[0] + combo[1] + combo[2] + combo[3];
    }
}