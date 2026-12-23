class Solution {
    public int maximumGain(String s, int x, int y) {
        char firstChar = x >= y ? 'a' : 'b';
        char secondChar = x >= y ? 'b' : 'a';
        int maxScore = Math.max(x, y);
        int minScore = Math.min(x, y);

        StringBuilder stack = new StringBuilder();
        int result = calcGain(s, firstChar, secondChar, maxScore, stack);
        result += calcGain(stack.toString(), secondChar, firstChar, minScore, new StringBuilder());

        return result;
    }

    private int calcGain(String s, char firstChar, char secondChar, int points, StringBuilder stack) {
        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            if (!stack.isEmpty() && stack.charAt(stack.length()-1) == firstChar && s.charAt(i) == secondChar) {
                stack.deleteCharAt(stack.length()-1);
                result += points;
            } else {
                stack.append(s.charAt(i));
            }
        }

        return result;
    }
}
