class Solution {
    public int maximumGain(String s, int x, int y) {
        Stack<Character> stack = new Stack<>();

        int minScore = Math.min(x, y);
        int maxScore = Math.max(x, y);
        char first = x >= y ? 'a' : 'b';
        char second = x >= y ? 'b' : 'a';

        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            char character = s.charAt(i);
            if (character == second && !stack.isEmpty() && stack.peek() == first) {
                stack.pop();
                result += maxScore;
            } else {
                stack.push(character);
            }
        }
        // aaaaabbbbbbbb

        int pending = 0;
        while (!stack.isEmpty()) {
            char character = stack.pop();
            if(character == first) {
                pending++;
            } else if (character == second) {
                if(pending > 0) {
                    result += minScore;
                    pending--;
                }
            } else {
                pending = 0;
            }
        }

        return result;
    }
}
