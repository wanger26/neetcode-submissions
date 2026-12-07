class Solution {
    public int maxProduct(int[] nums) {        
        int result = nums[0];
        int maxProduct = 1;
        int minProduct = 1;

        for(int num : nums) {
            int temp = num * maxProduct;
            maxProduct = Math.max(temp, Math.max(num * minProduct, num));
            minProduct = Math.min(temp, Math.min(num * minProduct, num));

            result = Math.max(result, maxProduct);
        }
        
        return result;
    }
}
