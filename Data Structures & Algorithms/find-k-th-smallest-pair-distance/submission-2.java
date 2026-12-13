class Solution {
    public int smallestDistancePair(int[] nums, int k) {
        Arrays.sort(nums);
        int maxNum = 0;
        for (int num : nums) {
            maxNum = Math.max(maxNum, num);
        }

        int left = 0;
        int right = maxNum;

        int result = 0;
        while (left <= right) {
            int difference = (left + right) / 2;

            int count = 0;

            int leftSlidingWindow = 0;
            for (int rightSlidingWindow = 0; rightSlidingWindow < nums.length;
                rightSlidingWindow++) {
                while (nums[rightSlidingWindow] - nums[leftSlidingWindow] > difference) {
                    leftSlidingWindow++;
                }

                count += rightSlidingWindow - leftSlidingWindow;
            }

            if(count < k) {
                left = difference + 1;
            } else {
                result = difference;
                right = difference - 1;
            }
        }

        return result;
    }
}
