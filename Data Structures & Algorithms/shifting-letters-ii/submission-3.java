class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int[] offset = new int[s.length() + 1];
        for(int[] shift : shifts) {
            int start = shift[0];
            int end = shift[1] + 1;
            boolean increasing = shift[2] == 1;

            offset[start] += increasing ? 1 : -1;
            offset[end] += increasing ? -1 : 1;
        }

        int currentOffset = 0;
        StringBuilder bldr = new StringBuilder();
        for(int i = 0; i < s.length(); i++) {
            currentOffset += offset[i];
            int offsetValue = currentOffset % 26;
            int charValue = s.charAt(i) - 'a';
            int nextCharIndex = (charValue + 26 + offsetValue) % 26;

            bldr.append((char)(nextCharIndex + 'a'));
        }

        return bldr.toString();
    }
}
