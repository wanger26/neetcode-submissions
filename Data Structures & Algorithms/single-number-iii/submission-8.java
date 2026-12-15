class Solution {
    public int[] singleNumber(int[] nums) {
        int xor = 0;
        for(int num : nums) {
            xor ^= num;
        }

        int locationOf1 = -1;
        for(int i = 0; i < 32 && locationOf1 == -1; i++) {
            if(((xor >>> i) & 1) == 1) {
                locationOf1 = i;
            }
        }

        int[] result = new int[2];
        for(int num : nums) {
            if(((num >>> locationOf1) & 1) == 1) {
                result[0] ^= num; 
            } else {
                result[1] ^= num; 
            }
        }

        return result;
    }
}