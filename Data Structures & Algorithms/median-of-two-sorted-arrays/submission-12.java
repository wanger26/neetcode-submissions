class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if(nums2.length < nums1.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int n = nums1.length;
        int m = nums2.length;

        int partitionSize = (n + m + 1) / 2;
        int left = 0;
        int right = n;

        while(left <= right) {
            int nums1Partition = (left + right) / 2;
            int nums2Partition = partitionSize - nums1Partition;

            int nums1LeftValue = nums1Partition == 0 ? Integer.MIN_VALUE : nums1[nums1Partition - 1];
            int nums1RightValue = nums1Partition == n ? Integer.MAX_VALUE : nums1[nums1Partition];
            int nums2LeftValue = nums2Partition == 0 ? Integer.MIN_VALUE : nums2[nums2Partition - 1];
            int nums2RightValue = nums2Partition == m ? Integer.MAX_VALUE : nums2[nums2Partition];

            if(nums1LeftValue <= nums2RightValue && nums2LeftValue <= nums1RightValue) {
                if((n + m) % 2 == 0) {
                    return (double)(Math.max(nums1LeftValue, nums2LeftValue) + Math.min(nums1RightValue, nums2RightValue)) / 2.0;
                }
                return Math.max(nums1LeftValue, nums2LeftValue);
            } else if (nums2RightValue < nums1LeftValue) {
                right = nums1Partition - 1;
            } else {
                left = nums1Partition + 1;
            }
        }

        return -1;
    }
}
