class Solution {
    public int minimizeXor(int num1, int num2) {
        int numberOfBits = Integer.bitCount(num2);

        int result = 0;
        for (int i = 30; i >= 0 && numberOfBits > 0; i--) {
            if (((num1 >> i) & 1) == 1) {
                result = (result | (1 << i));
                numberOfBits--;
            }
        }

        for (int i = 0; i < 31 && numberOfBits > 0; i++) {
            if (((num1 >> i) & 1) == 0) {
                result = (result | (1 << i));
                numberOfBits--;
            }
        }

        return result;
    }
}
