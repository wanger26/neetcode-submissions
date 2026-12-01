class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        // Time: O(n)
        // Space: O(n)
        Map<Integer, Integer> numToFreq = new HashMap<>();
        for(int num : nums) {
            numToFreq.put(num, numToFreq.getOrDefault(num, 0) + 1);
        }


        List<Integer>[] bucket = new List[nums.length + 1];
        for(Map.Entry<Integer, Integer> entry : numToFreq.entrySet()) {
            int number = entry.getKey();
            int frequency = entry.getValue();

            if(bucket[frequency] == null) {
                bucket[frequency] = new ArrayList<>();
            }
            bucket[frequency].add(number);
        }
        
        
        int kIndex = k - 1;
        int[] result = new int[k];
        for(int i = bucket.length - 1; i >= 0 && kIndex >= 0; i--) {
            if(bucket[i] == null) {
                continue;
            }

            for(int j = 0; j < bucket[i].size() && kIndex >= 0; j++) {
                result[kIndex] = bucket[i].get(j);
                kIndex--;
            }
        }

        return result;
        
    }
}
