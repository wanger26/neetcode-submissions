class Solution {
    public String repeatLimitedString(String s, int repeatLimit) {

        // Time: O(n)
        // Space: O(1)
        int[] charFrequency = new int[26];
        for (int i = 0; i < s.length(); i++) {
            charFrequency[s.charAt(i) - 'a']++;
        }

        StringBuilder result = new StringBuilder();

        boolean canExpand = true;
        int skipping = -1;

        while (canExpand) {
            canExpand = false;
            for (int i = 25; i >= 0 && !canExpand; i--) {
                if (charFrequency[i] > 0 && i != skipping) {
                    canExpand = true;

                    if (skipping > i && charFrequency[skipping] > 0) {
                        result.append((char) (i + 'a'));
                        charFrequency[i]--;
                    } else {
                        int numOfCharactersToAdd = Math.min(charFrequency[i], repeatLimit);
                        for (int j = 0; j < numOfCharactersToAdd; j++) {
                            result.append((char) (i + 'a'));
                            charFrequency[i]--;
                        }
                    }

                    skipping = i;
                }
            }
        }

        return result.toString();
    }
}
