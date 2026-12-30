class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        int n = words.length;
        boolean result = true;

        int[] charToRank = new int[26];
        Arrays.fill(charToRank, -1);

        for(int i = 0; i < order.length(); i++) {
            int characterIndex = order.charAt(i) - 'a';
            if(charToRank[characterIndex] != -1) {
                return false;
            }
            charToRank[characterIndex] = i;
        }

        
        for(int i = 0; i < n; i++) {
            String word = words[i];

            for(int j = i + 1; j < n; j++) {
                String word2 = words[j];

                int sharedLength = Math.min(word.length(), word2.length());
                int index = 0;
                while(index < sharedLength && word.charAt(index) == word2.charAt(index)) {
                    index++;
                }

                if(index == sharedLength) {
                    if(word2.length() < word.length()) {
                        return false;
                    }
                } else if (charToRank[word.charAt(index) - 'a'] > charToRank[word2.charAt(index) - 'a']) {
                    return false;
                }
            }
        }

        return true;
    }
}