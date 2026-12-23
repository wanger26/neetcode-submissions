class Solution {
    public int maximumGain(String s, int x, int y) {
        char firstChar = x >= y ? 'a' : 'b';
        char secondChar = x >= y ? 'b' : 'a';
        int maxScore = Math.max(x, y);
        int minScore = Math.min(x, y);

        Stack<Character> stack = new Stack<>();
        int result = calcGain(s, firstChar, secondChar, maxScore, stack);

        StringBuilder bldr = new StringBuilder();
        while (!stack.isEmpty()) {
            bldr.append(stack.pop());
        }

        result += calcGain(bldr.reverse().toString(), secondChar, firstChar, minScore, stack);

        return result;
    }

    private int calcGain(String s, char firstChar, char secondChar, int points, Stack<Character> stack) {
        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            if (!stack.isEmpty() && stack.peek() == firstChar && s.charAt(i) == secondChar) {
                stack.pop();
                result += points;
            } else {
                stack.push(s.charAt(i));
            }
        }

        return result;
    }
}
