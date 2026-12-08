class Solution {
    public int[] missingRolls(int[] rolls, int mean, int n) {
        int m = rolls.length;
        int currentSum = 0;
        for(int roll : rolls) {
            currentSum += roll;
        }

        int totalTargetSum = mean * (n + m);
        int targetSum = totalTargetSum - currentSum;

        if(targetSum < n || targetSum > 6*n) {
            return new int[0];
        }

        int[] result = new int[n];
        int sum = 0;
        int numbersLeft = n;
        for(int i = 0; i < n; i++) {
            int value = targetSum / numbersLeft;
            result[i] = value;
            targetSum -= value;
            numbersLeft--;
        }

        return result;
    }
}
