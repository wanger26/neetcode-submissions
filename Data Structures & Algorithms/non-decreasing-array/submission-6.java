class Solution {
    public boolean checkPossibility(int[] nums) {
        int deletions = 0;

        int prevPrevNum = Integer.MIN_VALUE;
        int prevNum = nums[0];
        for (int i = 1; i < nums.length && deletions < 2; i++) {
            int num = nums[i];

            if (num < prevNum) {
                deletions++;

                if (num < prevPrevNum) {
                    // Need to delete num
                    continue;
                } else {
                    // Delete previous num
                    prevNum = num;
                }
            } else {
                prevPrevNum = prevNum;
                prevNum = num;
            }
        }

        return deletions < 2;
    }
}