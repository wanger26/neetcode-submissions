class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int left = 0;

        int maxFrequency = 0;
        int result = 0;

        for(int right = 0; right < s.length(); right++) {
            int charIndex = s.charAt(right) - 'A';
            freq[charIndex]++;

            maxFrequency = Math.max(maxFrequency, freq[charIndex]);
            while(right - left + 1 - maxFrequency > k) {
                freq[s.charAt(left++) - 'A']--;
            }

            result = Math.max(result, right-left+1);
        }

        return result;
    }
}
