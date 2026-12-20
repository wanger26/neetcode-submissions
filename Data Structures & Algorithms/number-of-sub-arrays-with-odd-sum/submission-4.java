class Solution {

    private static int MODULE = (int)1e9+7;

    public int numOfSubarrays(int[] arr) {
        
        int result = 0;

        int sum = 0;
        int prevOddSums = 0;
        int prevEvenSums = 0;
        for(int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if(sum % 2 == 0) {
                result = (result + prevOddSums) % MODULE;
                prevEvenSums++;
            } else {
                result = (result + prevEvenSums + 1) % MODULE;
                prevOddSums++;
            }
        }

        return result;
    }
}