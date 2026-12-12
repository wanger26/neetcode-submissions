class Solution {
    public int minimumSubarrayLength(int[] nums, int k) {
        int[] bits = new int[31];

        int result = Integer.MAX_VALUE;

        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            for (int i = 0; i < 31; i++) {
                bits[i] += ((nums[right] >> i) & 1);
            }

            int current = toNumber(bits);

            while (current >= k && left <= right) {
                result = Math.min(result, right - left + 1);
                for (int i = 0; i < 31; i++) {
                    bits[i] -= ((nums[left] >> i) & 1);
                }
                left++;
                current = toNumber(bits);
            }
        }

        return result == Integer.MAX_VALUE ? -1 : result;
    }

    private int toNumber(int[] bits) {
        int number = 0;
        for (int i = 0; i < 31; i++) {
            if (bits[i] > 0) {
                number |= (1 << i);
            }
        }
        return number;
    }
}
