class Solution {
    public boolean find132pattern(int[] nums) {
        
        Stack<int[]> stack = new Stack<>();
        int smallest = nums[0];
        for(int i = 1; i < nums.length; i++) {
            int num = nums[i];
            if(num <= smallest) {
                smallest = num;
            } else if (stack.isEmpty() || stack.peek()[0] < num) {
                stack.push(new int[]{num, smallest});
            } else if(!stack.isEmpty() && num < stack.peek()[0] && stack.peek()[1] < num) {
                return true;
            }
        }

        return false;
    }
}
