class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int result = 0;

        int[] remainderFrequency = new int[k];
        remainderFrequency[0] = 1;

        int sum = 0;
        for(int num : nums) {
            sum += num;
            int remainder = ((sum % k) + k) % k;

            if(remainderFrequency[remainder] > 0) {
                result += remainderFrequency[remainder];
            }

            remainderFrequency[remainder]++;
        }

        return result;
    }
}