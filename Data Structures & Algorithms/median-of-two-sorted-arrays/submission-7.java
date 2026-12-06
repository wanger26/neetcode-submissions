class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        /*
        [1,2,4,7]  [2,3,5]
         |     |    |

        [1,2,2,3,4,5,7]

        median = 3
        */

        if(nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int n = nums1.length;
        int m = nums2.length;

        int left = 0;
        int right = n;

        int partitionSize = (n+m+1)/2;

        boolean isEven = (n + m) % 2 == 0;

        while(left <= right) {
            int nums1Partition = (left+right)/2;
            int nums2Partition = partitionSize - nums1Partition;

            int nums1Left = nums1Partition == 0 ? Integer.MIN_VALUE : nums1[nums1Partition-1];
            int nums1Right = nums1Partition >= n ? Integer.MAX_VALUE : nums1[nums1Partition];

            int nums2Left = nums2Partition == 0 ? Integer.MIN_VALUE : nums2[nums2Partition-1];
            int nums2Right = nums2Partition >= m ? Integer.MAX_VALUE : nums2[nums2Partition];

            if(nums1Left <= nums2Right && nums2Left <= nums1Right) {
                if(isEven) {
                    return (double)(Math.max(nums1Left, nums2Left) + Math.min(nums1Right, nums2Right)) / 2.0;
                } else {
                    return Math.max(nums1Left, nums2Left);
                }
            } else if (nums1Left > nums2Right) {
                right = nums1Partition - 1;
            } else {
                left = nums1Partition + 1;
            }
        }

        return -1;
    }
}
