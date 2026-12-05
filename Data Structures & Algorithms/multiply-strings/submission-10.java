class Solution {
    public String multiply(String num1, String num2) {

        if(num1.charAt(0) == '0' || num2.charAt(0) == '0') {
            return "0";
        }

        int n = num1.length();
        int m = num2.length();

        int[] result = new int[n+m];

        for(int i = n-1; i >= 0; i--) {
            int a = num1.charAt(i) - '0';
            for(int j = m-1; j >= 0; j--) {
                int b = num2.charAt(j) - '0';

                int sum = a * b + result[i+j+1];
                result[i+j+1] = sum % 10;
                result[i+j] += sum / 10;
            }
        }

        boolean skipLeadingZeros = true;
        StringBuilder bldr = new StringBuilder();
        for(int i = 0; i < result.length; i++) {
            if(skipLeadingZeros && result[i] == 0) {
                continue;
            } else if (skipLeadingZeros) {
                skipLeadingZeros = false;
            }

            bldr.append(result[i]);
        }

        return bldr.toString();
    }
}
