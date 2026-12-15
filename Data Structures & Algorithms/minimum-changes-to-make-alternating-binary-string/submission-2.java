class Solution {
    public int minOperations(String s) {
        int startWithOne = 0;
        int startWithZero = 0;

        for(int i = 0; i < s.length(); i++) {
            // Check required for 101010...
            if((i % 2 == 0 && s.charAt(i) != '1') || (i % 2 == 1 && s.charAt(i) != '0')) {
                startWithOne++;
            }

            // Check required for 010101...
            if((i % 2 == 0 && s.charAt(i) != '0') || i % 2 == 1 && s.charAt(i) != '1') {
                startWithZero++;
            }
        }

        return Math.min(startWithOne, startWithZero);
    }
}