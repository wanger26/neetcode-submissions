class Solution {
    public int[] canSeePersonsCount(int[] heights) {
        int n = heights.length;

        Stack<int[]> indexAndCanSeeStack = new Stack<>();
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            while (!indexAndCanSeeStack.isEmpty() && heights[i] >= heights[indexAndCanSeeStack.peek()[0]]) {
                int[] node = indexAndCanSeeStack.pop();
                int index = node[0];
                int numberOfPeopleSeen = node[1];

                result[index] = numberOfPeopleSeen + 1;
            }

            if (!indexAndCanSeeStack.isEmpty()) {
                indexAndCanSeeStack.peek()[1]++;
            }

            indexAndCanSeeStack.push(new int[]{i, 0});
        }

        while (!indexAndCanSeeStack.isEmpty()) {
            int[] node = indexAndCanSeeStack.pop();
            int index = node[0];
            int numberOfPeopleSeen = node[1];

            result[index] = numberOfPeopleSeen;
        }

        return result;
    }
}