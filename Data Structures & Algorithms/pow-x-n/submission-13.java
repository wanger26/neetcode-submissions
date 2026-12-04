class Solution {
    public double myPow(double x, int n) {
        double result = 1;

        long power = Math.abs((long)n);
        while(power > 0) {
            if(power % 2 != 0) {
                result *= x;
            }
            x *= x;
            power /= 2;
        }

        return n < 0 ? 1.0 / result : result;
    }
}
