class Solution {
    public String longestPalindrome(String s) {

        // TIme: O(n^2)
        // Space: O(1)
        int n = s.length();

        int resultIndex = 0;
        int longestPalindrome = 0;

        for (int i = n - 1; i >= 0; i--) {
            // Odd Check
            int left = i;
            int right = i;

            while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
                left--;
                right++;
            }

            if (right - left - 1> longestPalindrome) {
                longestPalindrome = right - left - 1;
                resultIndex = left + 1;
            }

            // Even Check
            left = i - 1;
            right = i;

            while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
                left--;
                right++;
            }

            if (right - left - 1> longestPalindrome) {
                longestPalindrome = right - left - 1;
                resultIndex = left + 1;
            }
        }

        return s.substring(resultIndex, resultIndex + longestPalindrome);
    }
}
