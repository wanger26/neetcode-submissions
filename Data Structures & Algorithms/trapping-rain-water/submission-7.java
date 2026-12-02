class Solution {
    public int trap(int[] height) {

        int n = height.length;

        int[] biggestValueLeft = new int[n];
        int[] biggestValueRight = new int[n];

        for(int i = 0; i < n; i++) {
            if(i == 0) {
                biggestValueLeft[i] = height[i];
                biggestValueRight[n-1-i] = height[n-1-i];
            } else {
                biggestValueLeft[i] = Math.max(height[i], biggestValueLeft[i-1]);
                biggestValueRight[n-1-i] = Math.max(height[n-1-i], biggestValueRight[n-i]);
            }
        }

        int result = 0;
        for(int i = 0; i < n; i++) {
            int maxContainerHeight = Math.min(biggestValueLeft[i], biggestValueRight[i]);
            result += maxContainerHeight - height[i];
        }

        return result;
    }
}
