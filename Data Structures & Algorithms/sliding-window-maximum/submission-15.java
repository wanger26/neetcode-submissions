class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        // 1,3,1,2,0,5
        // 1,2

        int n = nums.length;

        int[] result = new int[n + 1 - k];

        Deque<Integer> queue = new ArrayDeque<>();
        for(int i = 0; i < nums.length; i++) {
            int currentNum = nums[i];

            if(!queue.isEmpty() && i - queue.peekFirst() >= k) {
                queue.pollFirst();
            }

            while(!queue.isEmpty() && (nums[queue.peekLast()] < currentNum || i - queue.peekLast() >= k)) {
                queue.pollLast();
            }

            queue.add(i);

            if(i+1-k >= 0) {
                result[i+1-k] = nums[queue.peek()];
            }
        }

        return result;
    }
}
