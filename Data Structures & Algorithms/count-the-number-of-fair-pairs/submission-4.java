class Solution {
    public long countFairPairs(int[] nums, int lower, int upper) {
        Arrays.sort(nums);

        long result = 0;
        for (int i = 0; i < nums.length; i++) {
            int start = bs(nums, i + 1, (long) lower - nums[i]);
            int end = bs(nums, i + 1, (long) upper - nums[i] + 1);

            result += end - start;
        }

        return result;
    }

    private int bs(int[] nums, int left, long target) {
        int right = nums.length;
        while (left < right) {
            int pivot = (left + right) / 2;

            if (nums[pivot] < target) {
                left = pivot + 1;
            } else {
                right = pivot;
            }
        }

        return left;
    }
}
