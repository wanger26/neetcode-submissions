class Solution {
    public int numDecodings(String s) {

        int prevNumOfDecodings = 1;
        int prevPrevNumberOfDecodings = 0;

        for(int i = s.length() - 1; i >= 0; i--) {
            if(s.charAt(i) == '0') {
                prevPrevNumberOfDecodings = prevNumOfDecodings;
                prevNumOfDecodings = 0;
                continue;
            }

            int numberOfDecodings = prevNumOfDecodings;
            if(i + 1 < s.length() && (s.charAt(i) == '1' || (s.charAt(i) == '2' && s.charAt(i+1) < '7'))) {
                numberOfDecodings += prevPrevNumberOfDecodings;
            }

            prevPrevNumberOfDecodings = prevNumOfDecodings;
            prevNumOfDecodings = numberOfDecodings;
        }

        return prevNumOfDecodings;
    }
}
