class Solution {
    public int maximumGain(String s, int x, int y) {
        Stack<Character> stack = new Stack<>();

        int minScore = Math.min(x, y);
        int maxScore = Math.max(x, y);
        char first = x >= y ? 'a' : 'b';
        char second = x >= y ? 'b' : 'a';

        int firstCount = 0;
        int secondCount = 0;

        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            char character = s.charAt(i);
            if(character == first) {
                firstCount++;
            } else if (character == second) {
                if(firstCount > 0) {
                    firstCount--;
                    result += maxScore;
                } else {
                    secondCount++;
                }
            } else {
                result += Math.min(firstCount, secondCount) * minScore;
                firstCount = 0;
                secondCount = 0;
            }
        }

        return result + Math.min(firstCount, secondCount) * minScore;
    }
}
