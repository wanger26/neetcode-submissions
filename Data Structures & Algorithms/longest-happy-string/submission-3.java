class Solution {
    public String longestDiverseString(int a, int b, int c) {

        int[] freq = new int[3];
        freq[0] = a;
        freq[1] = b;
        freq[2] = c;

        StringBuilder result = new StringBuilder();
        while(freq[0] > 0 || freq[1] > 0 || freq[2] > 0) {

            int length = result.length();
            int notAllowed = -1;
            if(length >= 2 && result.charAt(length-1) == result.charAt(length-2)) {
                notAllowed = result.charAt(length-1) - 'a';
            }

            int biggest;
            int secondBiggest;
            if(freq[0] >= freq[1] && freq[0] >= freq[2]) {
                biggest = 0;
                secondBiggest = freq[1] >= freq[2] ? 1 : 2;
            } else if (freq[1] >= freq[0] && freq[1] >= freq[2]) {
                biggest = 1;
                secondBiggest = freq[0] >= freq[2] ? 0 : 2;
            } else {
                biggest = 2;
                secondBiggest = freq[0] >= freq[1] ? 0 : 1;
            }

            if(biggest == notAllowed && freq[secondBiggest] == 0) {
                return result.toString();
            } else if (biggest == notAllowed) {
                result.append((char)(secondBiggest + 'a'));
                freq[secondBiggest]--;
            } else {
                result.append((char)(biggest + 'a'));
                freq[biggest]--;
            }
        }

        return result.toString();
    }
}