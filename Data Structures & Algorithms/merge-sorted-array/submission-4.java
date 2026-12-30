class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        // [10,20,20,40,0,0]
        // [1,2]

        int nums1Index = m-1;
        int nums2Index = n-1;
        for(int insertIndex = n + m - 1; insertIndex >= 0; insertIndex--) {
            if(nums1Index < 0) {
                nums1[insertIndex] = nums2[nums2Index--];
            } else if(nums2Index < 0) {
                nums1[insertIndex] = nums1[nums1Index--];
            } else if (nums1[nums1Index] > nums2[nums2Index]) {
                nums1[insertIndex] = nums1[nums1Index--];
            } else {
                nums1[insertIndex] = nums2[nums2Index--];
            }
        }
    }
}