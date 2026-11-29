class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxQueue = new PriorityQueue<>((a,b) -> b - a);
        for(int stone : stones) {
            maxQueue.add(stone);
        }

        while(maxQueue.size() > 1) {
            int stone1 = maxQueue.poll();
            int stone2 = maxQueue.poll();
            maxQueue.add(Math.abs(stone1-stone2));
        }

        return maxQueue.peek();
    }
}
