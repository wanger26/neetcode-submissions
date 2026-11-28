class Solution {
    public String multiply(String num1, String num2) {

        // Time: O(m*n)
        // Time: O(m+n)
        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }

        int n = num1.length();
        int m = num2.length();

        int[] result = new int[n + m];

        for (int i = n - 1; i >= 0; i--) {
            int a = num1.charAt(i) - '0';

            for (int j = m - 1; j >= 0; j--) {
                int insertIndex = i + j + 1;
                int carryIndex = i + j;

                int b = num2.charAt(j) - '0';

                int sum = result[insertIndex] + (a * b);
                result[insertIndex] = sum % 10;
                result[carryIndex] += sum / 10;
            }
        }

        boolean leadingZero = true;
        StringBuilder bldr = new StringBuilder();
        for (int i = 0; i < result.length; i++) {
            if (result[i] != 0) {
                leadingZero = false;
            }

            if (leadingZero) {
                continue;
            }

            bldr.append(result[i]);
        }

        return bldr.toString();
    }
}
