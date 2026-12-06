class Solution {
    public int characterReplacement(String s, int k) {
        int result = 1;

        int[] windowFrequency = new int[26];
        int left = 0;

        int mostFrequent = 0;
        for(int right = 0; right < s.length(); right++) {
            int index = s.charAt(right) - 'A';
            windowFrequency[s.charAt(right) - 'A']++;

            if(mostFrequent < windowFrequency[index]) {
                mostFrequent = windowFrequency[index];
            }


            // While there are more chars that are not the most frequent then k. Remove
            while(right - left + 1 - mostFrequent > k) {
                windowFrequency[s.charAt(left++) - 'A']--;
            }

            result = Math.max(result, right - left + 1);
        }

        return result;
    }
}
