class Solution {

    private static int MODULE = (int)1e9+7;

    public int numOfSubarrays(int[] arr) {
        int currentSum = 0;
        int prevOddSums = 0;
        int prevEvenSums = 0;

        int result = 0;

        for(int num : arr) {
            currentSum += num;

            if(currentSum % 2 == 1) {
                result = (result + 1 + prevEvenSums) % MODULE;
                prevOddSums++;
            } else {
                result = (result + prevOddSums) % MODULE;
                prevEvenSums++;
            }
        }

        return result;
    }
}