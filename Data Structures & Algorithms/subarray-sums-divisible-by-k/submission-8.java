class Solution {
    public int subarraysDivByK(int[] nums, int k) {

        int result = 0;
        int sum = 0;
        int[] remainderFrequency = new int[k];
        remainderFrequency[0] = 1;
        for(int i = 0; i < nums.length; i++) {
            sum += nums[i];
            int remainder = ((sum % k) + k) % k;
            result += remainderFrequency[remainder];
            remainderFrequency[remainder]++;
        }

        return result;
    }
}