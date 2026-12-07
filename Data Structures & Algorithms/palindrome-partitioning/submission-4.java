class Solution {

    private List<List<String>> result;

    public List<List<String>> partition(String s) {
        this.result = new ArrayList<>();
        dp(s, 0, 0, 0, new ArrayList<>());
        return result;        
    }

    private void dp(String s, int left, int right, int charsUsed, List<String> current) {
        if(s.length() == right) {
            if(charsUsed == s.length()) {
                result.add(new ArrayList<>(current));
            }
            return;
        }

        // Option 1: Extend current window
        dp(s, left, right + 1, charsUsed, current);

        // Option 2: Start a new one
        if(isPalindrome(s, left, right)) {
            current.add(s.substring(left, right+1));
            dp(s, right+1, right+1, charsUsed + (right - left + 1), current);
            current.removeLast();
        }
    }


    private boolean isPalindrome(String s, int left, int right) {
        while(left <= right) {
            if(s.charAt(left++) != s.charAt(right--)) {
                return false;
            }
        }

        return true;
    }
}
