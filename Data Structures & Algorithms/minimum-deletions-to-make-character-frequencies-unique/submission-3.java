class Solution {
    public int minDeletions(String s) {

        // Time: O(n)
        // Space: O(1)
        int[] frequency = new int[26];
        for(int i = 0; i < s.length(); i++) {
            frequency[s.charAt(i) - 'a']++;
        }

        int result = 0;
        Arrays.sort(frequency);
        for(int i = 24; i >= 0; i--) {
            if(frequency[i] >= frequency[i+1]) {
                // Add the cost to delete to the next smallest number OR delete all. Whichever costs less.
                int deletions = Math.min(frequency[i], frequency[i] - (frequency[i+1] - 1));
                frequency[i] -= deletions;
                result += deletions;
            }
        }
        return result;
    }
}
