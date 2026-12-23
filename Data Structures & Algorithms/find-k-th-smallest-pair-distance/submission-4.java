class Solution {
    public int smallestDistancePair(int[] nums, int k) {
        int n = nums.length;

        Arrays.sort(nums);

        int result = 0;

        int left = 0;
        int right = nums[n-1];
        while(left <= right) {
            int difference = (left + right) / 2;

            int count = 0;
            int leftWindow = 0;

            for(int rightWindow = 0; rightWindow < n; rightWindow++) {
                while(nums[rightWindow] - nums[leftWindow] > difference) {
                    leftWindow++;
                }

                count += rightWindow - leftWindow;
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
