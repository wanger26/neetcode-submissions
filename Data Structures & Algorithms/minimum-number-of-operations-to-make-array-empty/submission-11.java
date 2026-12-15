class Solution {
    public int minOperations(int[] nums) {
        Map<Integer, Integer> numToFrequency = new HashMap<>();
        for(int num : nums) {
            numToFrequency.put(num, numToFrequency.getOrDefault(num, 0) + 1);
        }

        Map<Integer, Integer> memo = new HashMap<>();
        memo.put(0, 0);
        memo.put(1, 1);
        memo.put(2, 1);
        memo.put(3, 1);
        memo.put(4, 2);

        int result = 0;
        for(int frequency : numToFrequency.values()) {
            if(frequency == 1) {
                return -1;
            }

            result += dp(frequency, memo);
        }

        return result;
    }


    private int dp(int frequency, Map<Integer, Integer> memo) {
        System.out.println(frequency);
        if(memo.containsKey(frequency)) {
            return memo.get(frequency);
        }

        int numberOf3Operations = frequency / 3;
        memo.put(frequency, numberOf3Operations + dp(frequency % 3, memo));
        return memo.get(frequency);
    }
}