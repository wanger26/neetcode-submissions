class Solution {
    public int minFlips(String s) {
        int n = s.length();
        String string = s + s;

        StringBuilder zeroEvenBldr = new StringBuilder();
        for (int i = 0; i < string.length(); i++) {
            if (i % 2 == 0) {
                zeroEvenBldr.append('0');
            } else {
                zeroEvenBldr.append('1');
            }
        }

        String zeroEven = zeroEvenBldr.toString();

        int zeroAtEvensDifferences = 0;
        int zeroAtOddsDifferences = 0;

        int result = n;
        for (int i = 0; i < string.length(); i++) {
            char character = string.charAt(i);
            if (character == zeroEven.charAt(i)) {
                zeroAtOddsDifferences++;
            } else {
                zeroAtEvensDifferences++;
            }

            if (i >= n) {
                if (character == zeroEven.charAt(i-n)) {
                    zeroAtOddsDifferences--;
                } else {
                    zeroAtEvensDifferences--;
                }
            }

            if (i >= n) {
                result = Math.min(result, Math.min(zeroAtOddsDifferences, zeroAtEvensDifferences));
            }
        }

        return result;
    }
}
