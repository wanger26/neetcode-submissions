class Solution {
    public boolean find132pattern(int[] nums) {
        Stack<int[]> stack = new Stack<>();
        int smallest = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];

            if (num <= smallest) {
                smallest = num;
                continue;
            }

            while (!stack.isEmpty() && stack.peek()[0] <= num) {
                stack.pop();
            }

            if (!stack.isEmpty() && stack.peek()[1] < num) {
                return true;
            }

            stack.push(new int[] {num, smallest});
        }

        return false;
    }
}