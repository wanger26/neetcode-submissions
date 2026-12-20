class Solution {
    public String largestNumber(int[] nums) {
        PriorityQueue<String> minQueue = new PriorityQueue((b,a) -> (a+""+b).compareTo((b+""+a)));
        for(int num : nums) {
            minQueue.add(String.valueOf(num));
        }

        if(minQueue.peek().equals("0")) {
            return "0";
        }

        StringBuilder result = new StringBuilder();
        while(!minQueue.isEmpty()) {
            result.append(minQueue.poll());
        }

        return result.toString();
    }
}