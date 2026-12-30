class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        int[] charToRank = new int[26];

        for (int i = 0; i < order.length(); i++) {
            charToRank[order.charAt(i) - 'a'] = i;
        }

        for (int i = 1; i < words.length; i++) {
            String word1 = words[i - 1];
            String word2 = words[i];

            int sharedLength = Math.min(word1.length(), word2.length());
            int index = 0;

            while (index < sharedLength && word1.charAt(index) == word2.charAt(index)) {
                index++;
            }

            if (index == sharedLength) {
                if (word1.length() > word2.length()) {
                    return false;
                }
            } else if (charToRank[word1.charAt(index) - 'a']
                > charToRank[word2.charAt(index) - 'a']) {
                return false;
            }
        }

        return true;
    }
}