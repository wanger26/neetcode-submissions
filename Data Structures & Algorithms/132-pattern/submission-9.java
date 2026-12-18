class Solution {
    public boolean find132pattern(int[] nums) {
        Stack<int[]> jValueCandidates = new Stack<>();
        int currentMin = Integer.MAX_VALUE;

        for (int num : nums) {
            while (!jValueCandidates.isEmpty() && jValueCandidates.peek()[0] <= num) {
                jValueCandidates.pop();
            }

            if (!jValueCandidates.isEmpty() && jValueCandidates.peek()[1] < num) {
                return true;
            }

            jValueCandidates.push(new int[]{num, currentMin});
            currentMin = Math.min(currentMin, num);
        }

        return false;
    }
}
