class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        // Time: O(n)
        // Space: O(n)
        int n = temperatures.length;
        int[] result = new int[n];
        Stack<Integer> increasingTemp = new Stack<>();

        for(int i = 0; i < n; i++) {
            while(!increasingTemp.isEmpty() && temperatures[i] > temperatures[increasingTemp.peek()]) {
                int index = increasingTemp.pop();
                result[index] = i - index;
            }

            increasingTemp.push(i);
        }

        return result;
    }
}
