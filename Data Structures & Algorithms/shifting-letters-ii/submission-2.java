class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int n = s.length();
        int[] sShifts = new int[n+1];

        for(int[] shift : shifts) {
            int start = shift[0];
            int end = shift[1];
            int value = shift[2] == 0 ? -1 : 1;

            if(start == n) {
                continue;
            }

            sShifts[start] += value;
            sShifts[end+1] -= value;
        }

        int currentShift = 0;
        char[] result = s.toCharArray();
        for(int i = 0; i < n; i++) {
            currentShift += sShifts[i];
            int indexValue = ((result[i] - 'a') + (currentShift % 26) + 26) % 26;
            result[i] = (char)('a' + indexValue);
        }

        return new String(result);
    }
}
