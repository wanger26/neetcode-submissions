class Solution {
    public int tupleSameProduct(int[] nums) {

        Arrays.sort(nums);

        Set<Integer> numbers = new HashSet<>();
        for(int num : nums) {
            numbers.add(num);
        }

        int result = 0;
        for(int left = 0; left < nums.length - 3; left++) {
            for(int right = left + 3; right < nums.length; right++) {
                int target = nums[left] * nums[right];

                for(int i = left + 1; i < right; i++) {
                    if(target % nums[i] == 0) {
                        int otherNumber = target / nums[i];
                        if(nums[i] < otherNumber && numbers.contains(otherNumber)) {
                            result++;
                        }
                    }

                }
            }
        }

        return result * 8;
    }
}
