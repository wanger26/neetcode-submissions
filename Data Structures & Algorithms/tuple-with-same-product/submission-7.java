class Solution {
    public int tupleSameProduct(int[] nums) {
        Map<Integer, Integer> products = new HashMap<>();
        int result = 0;

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                int product = nums[i] * nums[j];

                int count = products.getOrDefault(product, 0);
                result += count;
                products.put(product, count + 1);
            }
        }

        return result * 8;
    }
}