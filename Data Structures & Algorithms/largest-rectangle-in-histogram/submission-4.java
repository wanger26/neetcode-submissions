class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<int[]> stack = new Stack<>();

        int result = 0;
        for (int i = 0; i < heights.length; i++) {
            int index = i;
            while (!stack.isEmpty() && heights[i] < stack.peek()[1] ) {
                int[] node = stack.pop();
                int startingIndex = node[0];
                int height = node[1];

                result = Math.max(result, (i - startingIndex) * height);
                index = startingIndex;
            }
            stack.push(new int[] {index, heights[i]});
        }

        while (!stack.isEmpty()) {
            int[] node = stack.pop();
            int startingIndex = node[0];
            int height = node[1];

            result = Math.max(result, (heights.length - startingIndex) * height);
        }

        return result;
    }
}
