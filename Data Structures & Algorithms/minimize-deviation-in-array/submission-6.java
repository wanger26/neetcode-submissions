class Solution {
    public int minimumDeviation(int[] nums) {

        // Time: O((n+k)logn) where k is the number of halfings
        // Space: O(n)

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b) -> b-a);
        int min = Integer.MAX_VALUE;

        for(int num : nums) {
            if(num % 2 == 1) {
                num *= 2;
            }
            maxHeap.add(num);
            min = Math.min(min, num);
        }

        int result = Integer.MAX_VALUE;
        while(true) {
            result = Math.min(result, maxHeap.peek() - min);
            if(maxHeap.peek() % 2 == 1) {
                return result;
            }

            int half = maxHeap.poll()/2;
            maxHeap.add(half);
            min = Math.min(min, half);
        }
    }
}
